package Tests;

import Tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.LoginPage;
import utils.ConfigReader;
import utils.WaitUtils;

public class LoginTest extends BaseTest {

    //Valid Login
    @Test(priority = 1)
    public void validLogin() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);
        String user = config.getProperty("valid.username");
        String pass = config.getProperty("valid.password");
        lp.loginValidUser();
        Thread.sleep(1000);
        String url = driver.getCurrentUrl();
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(url, "https://bstackdemo.com/?signin=true");
        System.out.println("Loged in successfully with al details ");
    }


    // Invalid Login
    @Test(priority = 2)
    public void invalidLogin() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);
        String user = config.getProperty("invalid.username");
        String pass = config.getProperty("invalid.password");
        lp.loginInvalidUser();
        Thread.sleep(2000);
        String error = lp.getErrorMessage();
        System.out.println(lp.getErrorMessage());
        Assert.assertTrue(error.contains("Your account has been locked."));
    }


    //Empty User
    @Test (priority = 3)
    public void emptyuser () throws InterruptedException{

        LoginPage lp = new LoginPage(driver);
        lp.loginEmteyUser();
        Thread.sleep(2000);
        System.out.println(lp.getEmptyErrorMessage());
    }
}
