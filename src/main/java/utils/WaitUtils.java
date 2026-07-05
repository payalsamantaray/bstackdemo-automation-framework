package utils;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class WaitUtils {

    WebDriver driver;
    WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementToBeVisible ( WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForElementToBeClickable (WebElement element){
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public Boolean untilInvisibility (By cartPanel){
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(cartPanel));
    }



    public void waitForUrlContains(String value) {
        wait.until(ExpectedConditions.urlContains(value));
    }

    public WebElement waitForClickability(By locator) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    public List<WebElement> visibilityOfAllElementsLocatedBy(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
}