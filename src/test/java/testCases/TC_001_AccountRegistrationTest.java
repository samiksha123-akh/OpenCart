
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import utilities.javaUtility;
import BaseClasss.BaseClass; 

public class TC_001_AccountRegistrationTest extends BaseClass {
   

    @Test
    public void verify_account_registration() throws InterruptedException {
    	 
    	

        HomePage hp = new HomePage(driver);
        javaUtility jutil=new javaUtility();
        Thread.sleep(8000);

        hp.clickOnMyAccountButton();
        Thread.sleep(8000);
  	    hp.clickRegister();
        Thread.sleep(8000);


        AccountRegistrationPage repage =
                new AccountRegistrationPage(driver);
        

        repage.setFirstName("samiksha");
        Thread.sleep(1000);

        repage.setLastName("mishra");
        Thread.sleep(1000);

        repage.setEmail("sam" + jutil.getRandomNumber() + "@gmail.com");//i am getting random number from utilities package
//        repage.setTelephone("3423686549");
        Thread.sleep(1000);

        repage.setPassword("admin123");

//        repage.setConfirmPassword("admin123");
        Thread.sleep(2000);

        repage.clickPrivacyPolicy();
        Thread.sleep(2000);

        repage.clickContinue();

  
//    	  catch(Exception e)
//    	  {
//    	      e.printStackTrace();
//
//    	      logger.error("Test failed due to: ", e);
//
//    	      Assert.fail("Test failed due to: " + e.getMessage(), e);
    	  
//    
//	  logger.info("***finished all testcases***");
//
 }
 
}
