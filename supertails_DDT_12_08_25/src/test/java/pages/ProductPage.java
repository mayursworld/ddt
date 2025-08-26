package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;

   // By clickonprdct =By.xpath("(//a[@data-item='product'])[1]");
    By addToCartBtn = By.xpath("//*[@id='AddToCart-template--16703736905966__main']");
    By goToCartbtn =By.xpath("//*[@id='goToCart_id']");
    By pincode =By.xpath("//*[@id='deliverypin']");
    By checkBtn =By.xpath("//*[text()='Check']");
    By coupon =By.xpath("//*[@id='cartcouponapply']");
    
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }
//    public void firstproduct() {
//		driver.findElement(clickonprdct).click();
//	}
    public void clickAddToCart() {
        driver.findElement(addToCartBtn).click();
    }
    public void clickGoToCart() {
        driver.findElement(goToCartbtn).click();
    }
    public void enterpincode() {
    	    driver.findElement(pincode).sendKeys("442907");
    }
    public void checkclick() {
    	driver.findElement(checkBtn).click();
    	}
    public void cocouponcode() {
	    driver.findElement(coupon).click();
    }
}
