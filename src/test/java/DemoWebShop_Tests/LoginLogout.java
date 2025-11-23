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

public class LoginLogout extends BaseClass {
//    WebDriver driver;
//    WebDriverWait wait;
//    String registeredEmail;

    
    public void loginWithValidCredentials(String email, String password) {
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @Test(priority = 1)
    public void ValidLoginFlow() {
        String registeredEmail = "parth" + System.currentTimeMillis() + "@gmail.com";

        driver.findElement(By.xpath("//a[@class='ico-register']")).click();
        driver.findElement(By.xpath("//input[@value='M']")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Nick");
        driver.findElement(By.id("LastName")).sendKeys("Jones");
        driver.findElement(By.id("Email")).sendKeys(registeredEmail);
        driver.findElement(By.name("Password")).sendKeys("temp123");
        driver.findElement(By.name("ConfirmPassword")).sendKeys("temp123");
        driver.findElement(By.id("register-button")).click();

        // Logging after registration
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-logout")));
        logout.click();

        // Login again
//        driver.findElement(By.className("ico-login")).click();
//        driver.findElement(By.id("Email")).sendKeys(registeredEmail);
//        driver.findElement(By.id("Password")).sendKeys("temp123");
//        driver.findElement(By.xpath("//input[@value='Log in']")).click();
        loginWithValidCredentials(registeredEmail, "temp123");

        // Assert login success
        WebElement dashboardEmail = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@href='/customer/info'])[1]"))
        );
        Assert.assertEquals(registeredEmail, dashboardEmail.getText(), "Login email does not match");

        // temporarily comment
//        wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-logout"))).click();
    }

    @Test(priority = 2)
    public void InvalidLoginFlow() {
        driver.findElement(By.cssSelector("a.ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("ojejerejto3@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("tfademp123");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        WebElement error = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".validation-summary-errors"))
        );
        Assert.assertTrue(error.getText().contains("unsuccessful"), "Expected unsuccessful login message");
    }

}
