package DemoWebShop_Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterLogin extends BaseClass {

    public void loginWithValidCredentials(String email, String password) {
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @Test(priority = 1)
    public void RegisterAndLogin() {
        String registeredEmail = "parth" + System.currentTimeMillis() + "@gmail.com";

        driver.findElement(By.xpath("//a[@class='ico-register']")).click();
        driver.findElement(By.xpath("//input[@value='M']")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Nick");
        driver.findElement(By.id("LastName")).sendKeys("Jones");
        driver.findElement(By.id("Email")).sendKeys(registeredEmail);
        driver.findElement(By.name("Password")).sendKeys("temp123");
        driver.findElement(By.name("ConfirmPassword")).sendKeys("temp123");
        driver.findElement(By.id("register-button")).click();

        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-logout")));
        logout.click();

        // ✅ Reuse login method
        loginWithValidCredentials(registeredEmail, "temp123");

        WebElement dashboardEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@href='/customer/info'])[1]")));
        Assert.assertEquals(dashboardEmail.getText(), registeredEmail);
    }
}
