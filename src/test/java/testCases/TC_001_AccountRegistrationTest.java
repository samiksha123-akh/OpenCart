
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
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

        Thread.sleep(8000);

        hp.clickOnMyAccountButton();
        Thread.sleep(8000);

        hp.clickRegister();
        Thread.sleep(8000);

        AccountRegistrationPage repage =
                new AccountRegistrationPage(driver);

        repage.setFirstName("samikshaaa");
        Thread.sleep(1000);

        repage.setLastName("mishra");
        Thread.sleep(1000);

        repage.setEmail(
                "sam" + jutil.getRandomNumber() + "@gmail.com"
        ); // Getting random number from utilities package

        // repage.setTelephone("3423686549");

        Thread.sleep(1000);

        repage.setPassword("admin123");

        // repage.setConfirmPassword("admin123");

        Thread.sleep(2000);

        // Privacy Policy checkbox - updated code
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement policy = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.name("agree")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                policy
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(policy)
        );

        if (!policy.isSelected()) {
            policy.click();
        }

        Thread.sleep(2000);

        repage.clickContinue();
        System.out.println("registration validation passed!");   

    }
}
