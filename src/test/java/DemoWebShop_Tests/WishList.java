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

public class WishList {
	WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void Launch() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
    }
    
    @Test(priority = 1)
    public void addItemToWishlist() {
        driver.findElement(By.linkText("Books")).click();

        // Wait for book list to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.item-box")));

        // Click on a specific product that surely has wishlist (like "Computing and Internet")
        driver.findElement(By.linkText("Computing and Internet")).click();

        // Wait for product detail page to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.product-name")));

        // Check if wishlist button exists
        List<WebElement> wishlistButtons = driver.findElements(By.cssSelector("input[value='Add to wishlist']"));

        if (wishlistButtons.size() > 0) {
            WebElement wishlistBtn = wishlistButtons.get(0);
            wishlistBtn.click();

            // Wait for wishlist count to update
            WebElement wishlistQty = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.wishlist-qty"))
            );

            wait.until(ExpectedConditions.textToBePresentInElement(wishlistQty, "1"));
            Assert.assertTrue(wishlistQty.getText().contains("1"), "Item not added to wishlist");
            System.out.println("✅ Item successfully added to wishlist.");
        } else {
            Assert.fail("❌ Wishlist button not found for this product.");
        }
    }
    
    @Test(priority=2)
    public void RemoveWishlist() {
    	driver.findElement(By.linkText("Apparel & Shoes")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Blue and green Sneaker"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.product-essential")));

        WebElement wishlistButton = driver.findElement(By.cssSelector("input[value='Add to wishlist']"));

        if (wishlistButton.isDisplayed()) {
            
        	wishlistButton.click();

            WebElement wishlistQty = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.wishlist-qty"))
            );

            wait.until(ExpectedConditions.textToBePresentInElement(wishlistQty, "1"));
            Assert.assertTrue(wishlistQty.getText().contains("1"), "Item not added to wishlist");
            
            wishlistQty.click();
            
            List<WebElement> RemoveCheckBoxs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@name='removefromcart' and @type='checkbox']")));
            for(WebElement RemoveCheckBox : RemoveCheckBoxs) {
            	RemoveCheckBox.click();
            }
            
            driver.findElement(By.cssSelector("input[name='updatecart']")).click();
            
//            wait.until(ExpectedConditions.textToBePresentInElement(wishlistQty, "0"));
            
            WebElement WishListEmptyMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.wishlist-content")));
            
            Assert.assertTrue(WishListEmptyMessage.getText().contains("The wishlist is empty!"), "Wishlist items not removed!!");
//            Assert.assertTrue(wishlistQty.getText().contains("0"), "Wishlist items not removed!!");
            
        } else {
            Assert.fail("❌ Wishlist button not found for this product.");
        }
    }
    
    @AfterClass
    public void exit() {
    	if(driver!=null) {
    		driver.quit();
    	}
    }
}
