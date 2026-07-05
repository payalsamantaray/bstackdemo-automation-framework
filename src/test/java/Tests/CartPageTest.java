package Tests;

import Pages.CartPage;
import org.testng.annotations.Test;

public class CartPageTest extends BaseTest{

    @Test
    public void CartPageTest () throws InterruptedException{
        CartPage ca = new CartPage(driver);
        ca.addMultipleItems();
        ca.removeAllProducts();
        System.out.println("Total Product in Bag is " + ca.cartCounts());
    }
}
