
package Listeners;

import org.openqa.selenium.OutputType;
import utilities.javaUtility;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import BaseClasss.BaseClass;

public class ListenersImp implements ITestListener {

    ExtentReports report;
    ExtentTest test;

    @Override
    public void onStart(ITestContext context) {

//        ExtentSparkReporter spark =
//                new ExtentSparkReporter("./reports/TestReport.html");  issee hr baar report overlap ho ja rha tha
    	//isly current date time ka code likh ke chipka diy ab new report hr baar bnaega and old report replace ho jayga
    	javaUtility jUtil = new javaUtility();

    	String time = jUtil.currentDateTimeStamp();

    	ExtentSparkReporter spark =
    	        new ExtentSparkReporter("./reports/TestReport_" + time + ".html");

        spark.config().setDocumentTitle("Automation Test Report");
        spark.config().setReportName("OpenCart Test Report");

        report = new ExtentReports();
        report.attachReporter(spark);

        report.setSystemInfo("Browser", "Chrome");
        report.setSystemInfo("Project", "OpenCart");

        System.out.println("Report configuration started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        test = report.createTest(result.getMethod().getMethodName());
        test.log(Status.INFO, "Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, result.getThrowable());

        try {
            BaseClass base = (BaseClass) result.getInstance();
            WebDriver driver = base.driver;

            String screenshot =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);

            test.addScreenCaptureFromBase64String(
                    screenshot, "Failure Screenshot");

        } catch (Exception e) {
            test.log(Status.WARNING,
                    "Screenshot could not be captured: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        report.flush();
        System.out.println("Report saved successfully");
    }
}
