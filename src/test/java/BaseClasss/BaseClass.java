package BaseClasss;



import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utilities.fileUtility;

import org.testng.annotations.Optional;


public class BaseClass {
    public WebDriver driver;
   
	 fileUtility FU = new fileUtility();

 
//1) yaha properties file se le rhe h browser ka value
//	    public void setupBrowser() throws IOException{
//		 String browser = FU.getDataFromPropertiesFile("browser");
//
//		 if (browser.equalsIgnoreCase("chrome")) {
//
//			    driver = new ChromeDriver();
//
//			} else if (browser.equalsIgnoreCase("firefox")) {
//
//			    driver = new FirefoxDriver();
//
//			} else {
//
//			    throw new IllegalArgumentException("Invalid browser: " + browser);
//			}
//	        driver.manage().window().maximize();
//
//	     }
//2)  yaha xmal se le rhe h browser ka valuee...abhi tk do tarike se browser value liy h ek properties se ekxml se

@Parameters("browser")
@BeforeClass(groups = "smoke")
public void setupBrowser(@Optional("") String browserFromXML) throws IOException {

    // First priority: Maven CMD
    String browser = System.getProperty("browser");

    // Second priority: TestNG XML
    if (browser == null || browser.trim().isEmpty()) {
        browser = browserFromXML;
    }

    // Third priority: Properties file
    if (browser == null || browser.trim().isEmpty()) {
        browser = FU.getDataFromPropertiesFile("browser");
    }

    System.out.println("Browser selected: " + browser);

    if (browser.equalsIgnoreCase("chrome")) {
        driver = new ChromeDriver();
    }
    else if (browser.equalsIgnoreCase("firefox")) {
        driver = new FirefoxDriver();
    }
    else if (browser.equalsIgnoreCase("edge")) {
        driver = new EdgeDriver();
    }
    else {
        throw new IllegalArgumentException(
            "Invalid browser name: " + browser);
    }

    driver.manage().window().maximize();
}

//@BeforeClass(groups="smoke")
//public void setupBrowser(String browser)
//{
//    if (browser.equalsIgnoreCase("chrome"))
//    {
//        driver = new ChromeDriver();
//    }
//    else if (browser.equalsIgnoreCase("firefox"))
//    {
//        driver = new FirefoxDriver();
//    }
//    else
//    {
//        throw new IllegalArgumentException(
//            "Invalid browser name: " + browser
//        );
//    }
//
//    driver.manage().window().maximize();
//}

	 @BeforeMethod(groups="smoke")
	 public void urlLaunch() throws IOException
	 {
		 String url = FU.getDataFromPropertiesFile("url");
		 System.out.println("url:"+driver.getCurrentUrl());
 //getting environment variables from jenkins...
		 String buildnum=System.getenv("BUILD_NUMBER");		 
		 String WORKSPACE=System.getenv("WORKSPACE");		 
	  


		 //for loggg...configuration.
//		 logger = LogManager.getLogger(this.getClass());
//            switch(br)
//            {
//            case "chrome": driver = new ChromeDriver();break;
//            case "edge": driver = new EdgeDriver();break;
//            case "firefox": driver = new FirefoxDriver();break;
//
//            default:System.out.println("browser is invalid");return;
//            }
//
//	        driver.manage().deleteAllCookies();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        driver.get(url);//properties file se url le rhe h
	        
//	        driver.get("https://your-website-url.com"); yaha directly pass kr rhe h   hardcore ho gya niche config
//	        file se url le rhe

//	        wait.until(ExpectedConditions.urlToBe("https://your-website-url.com"));

//	        driver.manage().timeouts()
//	              .implicitlyWait(Duration.ofSeconds(110));

//	        driver.get("https://www.opencart.com/");

	    }

	    @AfterClass
	    public void tearDown() {

	        driver.quit();
	    }
}


