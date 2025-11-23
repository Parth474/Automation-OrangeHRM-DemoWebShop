package DemoWebShop_Tests;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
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

public class AddToCart {
	WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void Launch() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
    }
    
    @Test (priority = 1)
    public void AddingToCart() {
        driver.findElement(By.xpath("(//a[contains(text(), 'Apparel & Shoes')])[1]")).click();

        Select sel = new Select(driver.findElement(By.id("products-orderby")));
        sel.selectByVisibleText("Price: Low to High");

        List<WebElement> products = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".item-box"))
        );

        Assert.assertTrue(products.size() > 0, "No products found!");

        WebElement firstProduct = products.get(0);
        String firstProductName = firstProduct.findElement(By.cssSelector("h2.product-title a")).getText();
        System.out.println("First product (Low to High): " + firstProductName);

        // Try clicking Add to cart
        firstProduct.findElement(By.cssSelector("input[value='Add to cart']")).click();

        // If product goes to detail page (like Blue Jeans), handle options
//        if (driver.getCurrentUrl().contains("blue-jeans")) {
//            // example: choose size, color etc. if required
//            WebElement sizeDrop = driver.findElement(By.id("product_attribute_6")); 
//            new Select(sizeDrop).selectByIndex(1);
//
//            WebElement colorDrop = driver.findElement(By.id("product_attribute_7"));
//            new Select(colorDrop).selectByIndex(1);
//
//            driver.findElement(By.id("add-to-cart-button-36")).click();
//        }
        
        // Now wait for success notification
        WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.bar-notification.success"))
        );
        Assert.assertTrue(successMsg.getText().contains("The product has been added"), "Product not added successfully!");

        // Verify cart quantity
        WebElement cartQty = driver.findElement(By.cssSelector("span.cart-qty"));
        Assert.assertTrue(cartQty.getText().contains("1"), "Cart was not updated!");
    }

    @Test(priority=2)
    public void ProductRemove() throws InterruptedException {
    	WebElement cartLink = driver.findElement(By.cssSelector("li#topcartlink"));
    	cartLink.click();
    	
    	WebElement removeItem = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[name='removefromcart']")));
    	removeItem.click();
    	
    	driver.findElement(By.cssSelector("input[name='updatecart']")).click();
    	
    	WebElement cartQty = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.cart-qty")));
    	
    	assertTrue(cartQty.getText().contains("0"), "Item was not remove"); 
    	
    }
    
    @AfterClass
    public void exit() {
    	if(driver!=null) {
    		driver.quit();
    	}
    }
}
