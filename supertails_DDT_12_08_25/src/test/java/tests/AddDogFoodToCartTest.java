package tests;

import base.BaseClass;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SearchResultsPage;
import pages.ProductPage;
import pages.SearchPage;

public class AddDogFoodToCartTest extends BaseClass {
	 @BeforeMethod
	    public void init() {
	        setUp();
	      
	    }
    @Test
    public void addFirstDogFoodToCart() throws InterruptedException {
        
        SearchPage search = new SearchPage(driver);
        search.searchProduct("dog food");

        
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        searchResults.clickFirstProduct();


        ProductPage product = new ProductPage(driver);
        product.clickAddToCart();
        
        Thread.sleep(10000);
        

        ProductPage Gotocrt = new ProductPage(driver);
        Gotocrt.clickGoToCart();
        

        ProductPage chkbtn = new ProductPage(driver);
        chkbtn.checkclick();
        
        JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");

       // ProductPage cocouponcodeapp= new ProductPage(driver);
        //cocouponcodeapp.cocouponcode();
        
        
        
    }
    
    @AfterMethod
    public void close() {
        tearDown();
    }
}
