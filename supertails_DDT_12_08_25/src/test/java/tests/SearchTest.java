package tests;

import base.BaseClass;
import pages.ProductPage;
import pages.SearchPage;
import pages.SearchResultsPage;
import utils.ExcelUtils;

import org.testng.annotations.*;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;

@Listeners(listeners.ExtentReportListener.class)
public class SearchTest extends BaseClass {
    SearchPage searchPage;

    @BeforeMethod
    public void init() {
        setUp();
        searchPage = new SearchPage(driver);
    }

    @DataProvider(name = "SearchData")
    public Object[][] getData() throws Exception {
        return ExcelUtils.getExcelData("C:\\Users\\Admin\\eclipse-workspace\\supertails_DDT_12_08_25\\testdata\\searchdata.xlsx", "Sheet1");
    }

    @Test(dataProvider = "SearchData")
    public void testSearch(String productName) throws InterruptedException {
        searchPage.searchProduct(productName);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains(productName.toLowerCase()),
                "Title does not contain search term!");
    
    
    SearchResultsPage searchResults = new SearchResultsPage(driver);
   searchResults.clickFirstProduct();
//
//
    ProductPage product = new ProductPage(driver);
   product.clickAddToCart();
//    
//    Thread.sleep(10000);
   Thread.sleep(10000);
   

   ProductPage Gotocrt = new ProductPage(driver);
   Gotocrt.clickGoToCart();
   

   ProductPage chkbtn = new ProductPage(driver);
   chkbtn.checkclick();
   
   JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,500)");
    }
    
    
    @Test
    public void testFailExample() {
        searchPage.searchProduct("dog food");
        
        // failure for reporting purpose
        Assert.assertTrue(driver.getTitle().contains("xyz-not-present"),
                "Forced failure: Title did not contain 'xyz-not-present'");
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}

