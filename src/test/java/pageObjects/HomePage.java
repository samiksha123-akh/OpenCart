//package pageObjects;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//
//public class HomePage extends BasePage {
////	WebDriver driver;
//	
//	public HomePage(WebDriver driver)
//	{
//		super(driver);
//	}
//	@FindBy(xpath = "//a[normalize-space()='Register']")
//	private WebElement registerButton;
//	
//	@FindBy(linkText="Login")
//	private WebElement  loginButton;
//	
//	public void clickRegister() {
//		registerButton.click();
//	}
//	public void clicklogin() {
//		loginButton.click();
//	}
//
//}

package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {


	WebDriverWait wait;

    public HomePage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @FindBy(xpath = "  //span[text()='My Account']") // MyAccount Page heading
    WebElement msgHeading;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    private WebElement registerButton;

    @FindBy(linkText = "Login")
    private WebElement loginButton;

    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton));
        registerButton.click();
    }
    public void getLoginButton() {
	 loginButton.click();
	  }
    public boolean isMyAccountPageExists()
    {
        try
        {
            return (msgHeading.isDisplayed());
        }
        catch(Exception e)
        {
            return false;
        }
        
    }
        public void clickOnMyAccountButton()
        {
        	msgHeading.click();
        }
    }
