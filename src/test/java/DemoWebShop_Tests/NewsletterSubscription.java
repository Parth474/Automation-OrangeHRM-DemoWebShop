package DemoWebShop_Tests;

import java.time.Duration;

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

public class NewsletterSubscription {
	WebDriver driver;
	WebDriverWait wait;
    private String existingEmail; // Store email used in first test for reuse

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }
    
    @Test(priority = 1)
    public void subscribeWithValidEmail() throws InterruptedException {
        String validEmail = "testuser" + System.currentTimeMillis() + "@gmail.com";
        existingEmail = validEmail;

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newsletter-email")));
        emailInput.clear();
        emailInput.sendKeys(validEmail);

        driver.findElement(By.id("newsletter-subscribe-button")).click();

        // Wait for either success or error message
        Thread.sleep(2000); // optional, for debugging

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newsletter-result-block")));
        String msgText = message.getText();
        System.out.println("Subscription message: " + msgText);

        Assert.assertTrue(msgText.contains("Thank you for signing up!"), "Subscription failed!");
    }


    @Test(priority = 2, dependsOnMethods = {"subscribeWithValidEmail"})
    public void subscribeWithExistingEmail() {
    	driver.navigate().refresh();

    
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newsletter-email")));
        emailInput.clear();
        emailInput.sendKeys(existingEmail); // use email from first test

        // Click Subscribe button
        driver.findElement(By.id("newsletter-subscribe-button")).click();

        // Wait for error message
        WebElement errorMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("newsletter-result-block"))
        );

        System.out.println("Subscription error message: " + errorMsg.getText());
        Assert.assertTrue(errorMsg.getText().contains("already"), "Expected error message for existing email not shown!");
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
