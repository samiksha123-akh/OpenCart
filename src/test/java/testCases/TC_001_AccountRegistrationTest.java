//
//package testCases;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//import pageObjects.AccountRegistrationPage;
//import pageObjects.HomePage;
//import utilities.javaUtility;
//import BaseClasss.BaseClass;
//
//public class TC_001_AccountRegistrationTest extends BaseClass {
//
//    @Test
//    public void verify_account_registration() throws InterruptedException {
//
//        HomePage hp = new HomePage(driver);
//        javaUtility jutil = new javaUtility();
//
//        Thread.sleep(2000);
//
//        hp.clickOnMyAccountButton();
//        Thread.sleep(2000);
//
//        hp.clickRegister();
//        Thread.sleep(200);
//
//        AccountRegistrationPage repage =
//                new AccountRegistrationPage(driver);
//
//        repage.setFirstName("samikshaaa");
//        Thread.sleep(700);
//
//        repage.setLastName("mishra");
//        Thread.sleep(700);
//
//        repage.setEmail(
//                "sam" + jutil.getRandomNumber() + "@gmail.com"
//        ); // Getting random number from utilities package
//
//        // repage.setTelephone("3423686549");
//
//        Thread.sleep(800);
//
//        repage.setPassword("admin123");
//
//        // repage.setConfirmPassword("admin123");
//
//        Thread.sleep(2000);
//
//        // Privacy Policy checkbox - updated code
//        WebDriverWait wait =
//                new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        WebElement policy = wait.until(
//                ExpectedConditions.presenceOfElementLocated(
//                        By.name("agree")
//                )
//        );
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});",
//                policy
//        );
//
//        wait.until(
//                ExpectedConditions.elementToBeClickable(policy)
//        );
//
//        if (!policy.isSelected()) {
//            policy.click();
//        }
//
//        Thread.sleep(2000);
//
//        repage.clickContinue();
//        System.out.println("registration validation passed!");   
//
//    }
//}

package testCases;

import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ElementClickInterceptedException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import utilities.javaUtility;
import BaseClasss.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass {

    @Test
    public void verify_account_registration() throws InterruptedException {

        HomePage hp = new HomePage(driver);
        javaUtility jutil = new javaUtility();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        // Open My Account
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='My Account']")
        ));

        hp.clickOnMyAccountButton();

        // Click Register
        Thread.sleep(1000);
        hp.clickRegister();

        // Create Account Registration Page object
        AccountRegistrationPage repage =
                new AccountRegistrationPage(driver);

        // Enter First Name
        repage.setFirstName("samikshaaa");

        // Enter Last Name
        repage.setLastName("mishra");

        // Enter unique Email
        repage.setEmail(
                "sam" + jutil.getRandomNumber() + "@gmail.com"
        );

        // Enter Telephone if required
        // repage.setTelephone("3423686549");

        // Enter Password
        repage.setPassword("admin123");

        // Confirm Password if required
        // repage.setConfirmPassword("admin123");

        // Privacy Policy checkbox
        WebElement policy = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("agree")
                )
        );

        // Scroll checkbox to the center of the viewport
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                policy
        );

        // Wait for any animation or page layout change to settle
        wait.until(ExpectedConditions.visibilityOf(policy));

        wait.until(
                ExpectedConditions.elementToBeClickable(policy)
        );

        // Select checkbox only when not already selected
        if (!policy.isSelected()) {

            try {
                policy.click();

            } catch (ElementClickInterceptedException e) {

                System.out.println(
                        "Privacy Policy checkbox click was intercepted."
                );

                System.out.println(
                        "Current URL: " + driver.getCurrentUrl()
                );

                System.out.println(
                        "Checkbox displayed: " + policy.isDisplayed()
                );

                System.out.println(
                        "Checkbox enabled: " + policy.isEnabled()
                );

                System.out.println(
                        "Checkbox selected: " + policy.isSelected()
                );

                // Identify the element receiving the click
                Object blocker = ((JavascriptExecutor) driver)
                        .executeScript(
                                "var el = arguments[0];" +
                                "var r = el.getBoundingClientRect();" +
                                "return document.elementFromPoint(" +
                                "r.left + r.width/2, r.top + r.height/2" +
                                ");",
                                policy
                        );

                System.out.println(
                        "Element at checkbox center: " + blocker
                );

                // Preserve the original failure for diagnosis
                throw e;
            }
        }

        // Verify checkbox selection
        if (!policy.isSelected()) {
            throw new AssertionError(
                    "Privacy Policy checkbox was not selected."
            );
        }

        System.out.println(
                "Privacy Policy checkbox selected successfully."
        );

        // Click Continue
        repage.clickContinue();

        System.out.println(
                "Registration form submitted."
        );
    }
}
