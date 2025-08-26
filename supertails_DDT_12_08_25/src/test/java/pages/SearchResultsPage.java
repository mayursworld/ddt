package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {
    WebDriver driver;

     //By firstProduct = By.xpath("//*[@class='product_8017757602030 findify-components--cards--product findify-components--cards--product__vertical']");
    By firstProduct = By.xpath("(//a[@data-item='product'])[1]");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}
