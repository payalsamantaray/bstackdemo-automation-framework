package Tests;

import Pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class CheckoutTest extends BaseTest {

    @Test
    public void addAllProducts () throws InterruptedException{
        CheckoutPage c = new CheckoutPage(driver);
        c.addProducts();
        Thread.sleep(2000);

        c.loginIfRequired(
               ConfigReader.get("valid.username"),
               ConfigReader.get("valid.password")
       );

        Thread.sleep(5000);
        c.enterFirstname(ConfigReader.get("FirstName"));
        c.enterLastname(ConfigReader.get("LastName"));
        c.addressDetails(ConfigReader.get("Address"));
        c.statename(ConfigReader.get("State"));
        c.pincode(ConfigReader.get("PostalCode"));
        c.submitDetails();
        Thread.sleep(3000);


        String cm = c.getconfirmmessage();
        Assert.assertTrue(cm.contains("Your Order has been successfully placed."));


        /*String url = driver.geturrentUrl();
        Assert.assertEquals(url, "https://bstackdemo.com/confirmation");*/



    }


}
