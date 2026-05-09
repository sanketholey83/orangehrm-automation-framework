package base;

import java.time.Duration;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import utils.ExtentManager;
import utils.ScreenshotUtils;

public class BaseTest {

    public static WebDriver driver; 
    
    ExtentReports extent;
    ExtentTest test;
    
    public ExtentReports getExtent() {
        if (extent == null) {
            extent = ExtentManager.getInstance();
        }
        return extent;
    }
    
    @BeforeMethod
    public void initialization(Method method)
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://opensource-demo.orangehrmlive.com/");
        
        test = getExtent().createTest(method.getName());
    }
    
    //Reusable Login
    
    public void loginToApplication(String username, String password) {

        LoginPage login = new LoginPage(driver);

        login.enteredusername(username);
        login.enteredpassword(password);
        login.loginbtnClick();
    }
    
    @AfterMethod
    public void tearDown(ITestResult result)
    {
    	if (result.getStatus() == ITestResult.FAILURE) {

            test.fail("Test Failed");

            ScreenshotUtils.captureScreenshot(driver, result.getName());

            try {
                test.addScreenCaptureFromPath(
                        "Screenshots/" + result.getName() + ".png"
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        }
    	driver.quit();
    	
    	getExtent().flush();
    }
    
}

