package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClasss.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import utilities.DataProviders;

public class TC_003_LoginDDT extends BaseClass {
	@Test(dataProvider="loginData",dataProviderClass=DataProviders.class)

	public void verify_loginDDT(String email,String pwd) {

	            // HomePage
	            HomePage HP = new HomePage(driver);
	            HP.clickRegister();
//	            HP.clicklogin();

	            // Login
	            LoginPage LP = new LoginPage(driver);
//	            LP.setEmail(p.getProperty("email"));/1) i am getting error but this value i amgetting from config.property
//	            LP.setPassword(p.getProperty("pwd"));
	            
//	            2) getting from data provider(2nd way to get data from external source from dataproivedre)
	            LP.setEmail(email);
	            LP.setEmail(pwd);
	            LP.clickLogin();

	            // My Account
	          

//	            Assert.assertTrue(targetPage);

	            // Assert.assertEquals
//	            Assert.assertEquals(targetPage, true, "Login failed");
	    }
	}


