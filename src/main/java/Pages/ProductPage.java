package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductPage {
    WebDriver driver;
    WaitUtils wait;


    public ProductPage (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
        wait = new WaitUtils(driver);
    }

    @FindBy (xpath = "//div[@class='shelf-item'][1]")
    WebElement firstProduct;

    @FindBy (xpath= "//*[@id=\"1\"]//p")
    WebElement  productname;

    @FindBy (xpath = "//div[text()='Add to cart'][1]")
    WebElement addtocart;

    @FindBy (css = ".shelf-item__title")
    List<WebElement> products;

    @FindBy (xpath = "//div[@class=\"val\"]")
    List<WebElement> prices;

    @FindBy(xpath = "//div[@class=\"sort\"]")
    WebElement sortDropdown;

    public void addTocard (){
        firstProduct.click();
        addtocart.click();
    }

    public String getproductname (){
        return productname.getText();
    }

    public int getproductlist (){
        return products.size();
    }



    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();

        for (WebElement p : products) {
            names.add(p.getText());
        }

        return names;
    }


    public List<String> getProductPrices() {
        List<String> priceList = new ArrayList<>();

        for (WebElement p : prices) {
            String text = p.getText().trim();
            priceList.add(text);
        }

        return priceList;
    }


    public void selectSortOption(){
        sortDropdown.click();
    }


}
