package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WaitUtils wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtils(driver);
    }

    @FindBy(id = "signin")
    WebElement signIn;

    @FindBy(id = "username")
    WebElement username;

    @FindBy(xpath = "//div[text()='demouser']")
    WebElement validUsername;


    @FindBy(xpath = "//div[text()='locked_user']")
    WebElement invalidUsername;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(xpath = "//div[text()='testingisfun99']")
    WebElement validPassword;

    @FindBy(xpath = "//div[text()='testingisfun99']")
    WebElement invalidPassword;

    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement loginButton;

    @FindBy (xpath = "//*[@id=\"__next\"]/div[2]/div/form/div[2]/h3")
    WebElement errormessage;

    @FindBy(xpath = "//div[@id=\"__next\"]//div[2]//div//form//div[2]//h3")
    WebElement errMsg;

    public void loginValidUser() {

        //Valid username
        signIn.click();
        wait.waitForVisibility(By.id("username"));
        username.click();
        validUsername.click();
        password.click();
        validPassword.click();
        loginButton.click();
    }

        public void loginInvalidUser (){
        //Invalid Username
        signIn.click();
        wait.waitForVisibility(By.id("username"));
        username.click();
        invalidUsername.click();
        password.click();
        invalidPassword.click();
        loginButton.click();
    }


    public String getErrorMessage() {
        wait.waitForVisibility(By.xpath("//*[@id=\"__next\"]/div[2]/div/form/div[2]/h3"));
        return errormessage.getText();
    }

    public void  loginEmteyUser (){
       //Empty user
        signIn.click();
        wait.waitForVisibility(By.xpath("//button[@id=\"login-btn\"]")).click();

    }

    //Valid Emty Error message.
       public String getEmptyErrorMessage() {
        return errMsg.getText();

        }
    }




