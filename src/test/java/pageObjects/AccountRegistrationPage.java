package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountRegistrationPage extends BasePage {

	    // Constructor
	    public AccountRegistrationPage(WebDriver driver) {
			super(driver);
	      
	    }

	    // First Name
	    @FindBy(xpath = "//input[@id='input-firstname']")
	    private WebElement firstName;

	    // Last Name
	    @FindBy(xpath = "//input[@id='input-lastname']")
	    private WebElement lastName;

	    // Email
	    @FindBy(xpath = "//input[@id='input-email']")
	    private WebElement email;

	    // Telephone
	    @FindBy(xpath = "//input[@id='input-telephone']")
	    private WebElement telephone;

	    // Password
	    @FindBy(xpath = "//input[@id='input-password']")
	    private WebElement password;

	    // Confirm Password
	    @FindBy(xpath = "//input[@id='input-confirm']")
	    private WebElement confirmPassword;

	    // Privacy Policy Checkbox
	    @FindBy(xpath = "//input[@name='agree']")
	    private WebElement privacyPolicy;

	    // Continue Button / Register Account
	    @FindBy(xpath = "//button[text()='Continue']")
	    private WebElement continueButton;
	    
        //  msjconfirmation...
	    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	    private WebElement msjconfirmation ;


	    // Setters

	    public void setFirstName(String fname) {
	        firstName.sendKeys(fname);
	    }

	    public void setLastName(String lname) {
	        lastName.sendKeys(lname);
	    }

	    public void setEmail(String mail) {
	        email.sendKeys(mail);
	    }

	    public void setTelephone(String phone) {
	        telephone.sendKeys(phone);
	    }

	    public void setPassword(String pwd) {
	        password.sendKeys(pwd);
	    }

	    public void setConfirmPassword(String confirmPwd) {
	        confirmPassword.sendKeys(confirmPwd);
	    }

	    public void clickPrivacyPolicy() {
	        privacyPolicy.click();
	    }

	    public void clickContinue() {
	        continueButton.click();
	     // Solution 1: Using submit()
	      
//	            continueButton.submit();

	        // Solution 2: Using Actions Class
	      
//	            Actions act = new Actions(driver);
//	            act.click(continueButton).perform();
	        

	        // Solution 3: Using JavaScriptExecutor
	        
//	            JavascriptExecutor js = (JavascriptExecutor) driver;
//	            js.executeScript("arguments[0].click();", continueButton);
	        

	        // Solution 4: Using Keyboard Action (RETURN Key)
	       
//	            continueButton.sendKeys(Keys.RETURN);
	        

	        // Solution 5: Using WebDriverWait (Explicit Wait)
	      
//	            WebDriverWait wait =
//	                    new WebDriverWait(driver, Duration.ofSeconds(10));
//
//	            wait.until(
//	                    ExpectedConditions.elementToBeClickable(continueButton)
//	            ).click();
	    }
	        
	     // Get Confirmation Message using try-catch
	         public String  getmsjconfirmation() {
	            try {
	                return msjconfirmation.getText();
	            } catch (Exception e) {
	                return e.getMessage();
	            }
	        }
	
}
