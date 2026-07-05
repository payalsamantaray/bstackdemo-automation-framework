package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

public class CheckoutPage {

    WebDriver driver;
    WaitUtils wait;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtils(driver);
    }

    @FindBy(xpath = "//div[@class=\"shelf-item__buy-btn\"]")
    List<WebElement> addButtons;

    @FindBy(xpath = "//div[@class=\"buy-btn\"]")
    WebElement checkOutButton;

    @FindBy(id = "username")
    WebElement username;

    @FindBy(xpath = "//div[text()='demouser']")
    WebElement validUsername;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(xpath = "//div[text()='testingisfun99']")
    WebElement validPassword;


    @FindBy(id = "login-btn")
    WebElement loginBtn;


    //Shipping Details
    @FindBy(xpath = "//input[@id=\"firstNameInput\"]")
    WebElement firstName;

    @FindBy(xpath = "//input[@id=\"lastNameInput\"]")
    WebElement lastName;

    @FindBy(xpath = "//input[@id=\"addressLine1Input\"]")
    WebElement addressName;

    @FindBy(xpath = "//input[@id=\"provinceInput\"]")
    WebElement stateName;

    @FindBy(xpath = "//input[@id=\"postCodeInput\"]")
    WebElement postalCode;

    @FindBy(xpath = "//button[text () =\"Submit\"]")
    WebElement submitButton;

    @FindBy(xpath = "//legend[@id=\"confirmation-message\"]")
    WebElement confirmationmsg;


    public void addProducts() {
        addButtons.get(0).click();
        addButtons.get(1).click();
        checkOutButton.click();
    }

    public void loginIfRequired(String user, String pass){

        if (driver.findElements(By.id("username")).size() > 0) {

            System.out.println("Login required");
            username.click();
            validUsername.click();
            password.click();
            validPassword.click();
            loginBtn.click();

        } else {
            System.out.println("Login not required");
        }
    }


    public void enterFirstname(String firstname) {
        firstName.sendKeys(firstname);
    }

    public void enterLastname(String lastname) {
        lastName.sendKeys(lastname);
    }

    public void addressDetails(String address) {
        addressName.sendKeys(address);
    }

    public void statename(String state) {
        stateName.sendKeys(state);
    }

    public void pincode(String pincode) {
        postalCode.sendKeys(pincode);
    }

    public void submitDetails (){
        submitButton.click();
    }

    public String getconfirmmessage (){
       return confirmationmsg.getText();
    }
}
