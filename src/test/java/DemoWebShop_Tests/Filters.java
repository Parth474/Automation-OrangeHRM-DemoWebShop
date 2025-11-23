package DemoWebShop_Tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Filters {
	WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void Launch() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
    }
    
    @Test(priority=1)
    public void verifyCategoryFilter() {
        // Navigate to Apparel & Shoes
        driver.findElement(By.linkText("Apparel & Shoes")).click();

        // Collect all product titles
        List<WebElement> productTitles = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("h2.product-title a"))
        );

        Assert.assertTrue(productTitles.size() > 0, "No products found in category!");

        // Verify category keyword appears in the breadcrumb or page title
        WebElement breadcrumb = driver.findElement(By.cssSelector("strong.current-item"));
        Assert.assertTrue(breadcrumb.getText().contains("Apparel & Shoes"), "Wrong category loaded!");
    }
    
    @Test(priority=2)
    public void SortFilter() {
    	driver.findElement(By.linkText("Books")).click();
    	
    	
    	Select dd = new Select(driver.findElement(By.id("products-orderby")));
    	dd.selectByVisibleText("Price: High to Low");
    	
    	List<WebElement> prices = wait.until(
    			ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("span.actual-price"))
    	);
    	List<Double> priceList = new ArrayList<>();
    	
    	for(WebElement price : prices) {
    		String priceText = price.getText();
    		priceText = priceText.replaceAll("[^0-9.]", "");
    		double doublePrice = Double.parseDouble(priceText);
    		priceList.add(doublePrice);
    	}
    	
    	boolean isSorted = true;
    	for(int i=0; i<priceList.size()-1; i++) {
    		if(priceList.get(i)<priceList.get(i+1)) {
    			isSorted = false;
    			break;
    		}
    	}
    	
    	Assert.assertTrue(isSorted, "Filter not works properly");
    	
    	
    }
    
    @AfterClass
    public void exit() {
    	if(driver!=null) {
    		driver.quit();
    	}
    }
}
