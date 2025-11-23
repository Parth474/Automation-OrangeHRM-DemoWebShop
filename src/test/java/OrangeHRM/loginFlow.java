package OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginFlow extends BaseTest{
	@Test(priority=1)
	public void Login() throws InterruptedException {
		driver.findElement(By.cssSelector("input[name='username']")).sendKeys("Admin");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		WebElement dashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
		Assert.assertTrue(dashboard.isDisplayed(), "Login Failed");
//		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("img[class='oxd-userdropdown-img']"))).click();
		
		Actions ac = new Actions(driver);
		WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
		ac.moveToElement(logoutBtn).click().perform();
		
		WebElement loginText = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h5[text()='Login']")));
		Assert.assertEquals(loginText.getText(), "Login");
		Thread.sleep(3000);
	}
	
	@Test(priority = 2)
	public void invalidLogin() throws InterruptedException {
		driver.findElement(By.cssSelector("input[name='username']")).sendKeys("Admin");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
//		WebElement loginErrorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Invalid']")));
//		
//		Assert.assertTrue(loginErrorMsg.getText().contains("Invalid"), "Error not displayed");
		
		WebElement errorMsg = wait.until(
				ExpectedConditions.presenceOfElementLocated(
						By.cssSelector("p.oxd-text.oxd-text--p.oxd-alert-content-text")
				)
		);

		// wait a moment for animation or opacity transition
		wait.until(ExpectedConditions.visibilityOf(errorMsg));

		Assert.assertTrue(errorMsg.getText().contains("Invalid credentials"), "Error message not displayed");

		Thread.sleep(3000);
	}
}
