package DemoWebShop_Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchProduct {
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
    public void SearchProduct() {
    	driver.findElement(By.id("small-searchterms")).sendKeys("Shoe");
    	driver.findElement(By.xpath("//input[@value='Search']")).click();
    	
    	
    	List<WebElement> searchProducts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='product-grid']")));
    	
    	Assert.assertTrue(searchProducts.size()>0);
    }
    
    @Test(priority=2)
    public void InvalidProduct() {
    	driver.findElement(By.id("small-searchterms")).sendKeys("Bike");
    	driver.findElement(By.xpath("//input[@value='Search']")).click();
    	
    	WebElement ErrorMessage = driver.findElement(By.xpath("//div[@class='search-results']"));
//    	WebElement products = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='product-grid']")));
    	
    	Assert.assertTrue(ErrorMessage.getText().contains("No products"));
    }
    
    @AfterClass
    public void exit() {
    	if(driver!=null) {
    		driver.quit();
    	}
    }
}
