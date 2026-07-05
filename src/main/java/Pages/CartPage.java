package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

public class CartPage {

    WebDriver driver;
    WaitUtils wait;
    JavascriptExecutor js;

    public CartPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtils(driver);
        js = (JavascriptExecutor)driver;
    }

    @FindBy (xpath = "//div[@class=\"shelf-item__buy-btn\"]")
    List<WebElement> addButtons;

    @FindBy(css = ".bag__quantity")
    WebElement cartCount;


    public void addMultipleItems () {
        addButtons.get(0).click();
        addButtons.get(1).click();
        addButtons.get(2).click();
    }

    public void removeAllProducts() {

        while (driver.findElements(By.xpath("//button[text()='Remove']")).size() > 0)
        {driver.findElements(By.xpath("//button[text()='Remove']")).get(0).click();
        }

    }

    public int cartCounts() {
        String text = cartCount.getText().trim();

        if (text.isEmpty()) {
            return 0;
        }
         return Integer.parseInt(text);
    }
}
