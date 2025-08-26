
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchPage {
    WebDriver driver;
    WebDriverWait wait;

    By searchBox = By.xpath("//*[@id='mainfrm']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchProduct(String productName) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        element.clear();
        element.sendKeys(productName);
        element.sendKeys(Keys.ENTER);
    }
}

