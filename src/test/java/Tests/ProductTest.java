package Tests;

import Pages.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import utils.WaitUtils;

public class ProductTest extends BaseTest {

    @Test
    public void Producttest () throws InterruptedException{
        ProductPage pt = new ProductPage(driver);
        pt.selectSortOption();
        pt.addTocard();
        System.out.println("Total Number of products is" + pt.getproductlist());
        System.out.println("All Prices is " + pt.getProductPrices());
        System.out.println("Select Prodcut Name is " +pt.getproductname());
        System.out.println(pt.getProductNames());
    }
}