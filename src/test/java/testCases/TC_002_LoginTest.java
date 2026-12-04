
package testCases;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import BaseClasss.BaseClass;

public class TC_002_LoginTest extends BaseClass {

    @Test(groups ={"smoke","sanity"})
    public void verifyLogin() throws InterruptedException {

   
        	// AccountRegistrationPage object
        	AccountRegistrationPage arp=new AccountRegistrationPage(driver);
        	
        	

            // HomePage
            HomePage HP = new HomePage(driver);
            Thread.sleep(550);
            HP.clickOnMyAccountButton();
            Thread.sleep(550);

            HP.getLoginButton();
            Thread.sleep(550);


            // Login
            LoginPage lp=new LoginPage(driver);
            lp.setEmail("samiksharaj1990@gmail.com");
            lp.setPassword("sam@123");
            lp.clickLogin();
         // Verify page title
            String actualTitle = driver.getTitle();
            String expectedTitle = "Account Login";

            Assert.assertEquals(actualTitle, expectedTitle,
                    "Login validation failed: Page title does not match!");

            System.out.println("Login validation passed!");   

        }
    }

