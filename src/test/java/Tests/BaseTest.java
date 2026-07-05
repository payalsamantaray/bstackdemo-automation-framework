package Tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.ExtentReportManager;
import utils.WebDriverFactory;

import java.lang.reflect.Method;
import static utils.ExtentReportManager.extent;

public class BaseTest {

    protected WebDriver driver;
    ConfigReader config;
    ExtentReports extent;
    ExtentTest test;


    @BeforeMethod
    public void setup(Method method) {

        config = new ConfigReader();
        driver = WebDriverFactory.getDriver(config.getProperty("browser"));
        driver.get(config.getProperty("url"));
        driver.manage().window().maximize();
        extent = ExtentReportManager.getReport();
        //test = extent.createTest("Login Test");
        test = extent.createTest(method.getName());
        Reporter.log("Test running", true);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
        extent.flush();
    }
}