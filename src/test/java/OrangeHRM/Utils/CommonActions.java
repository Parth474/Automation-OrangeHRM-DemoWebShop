package OrangeHRM.Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import OrangeHRM.BaseTest;

public class CommonActions extends BaseTest {

	/**
	 * Performs a login with default valid credentials (Admin/admin123). If you want
	 * different credentials pass them and create an overloaded method.
	 */
	public void loginWithValidCredentials() {
// ensure fields are visible and interactable
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='username']"))).clear();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='username']")))
				.sendKeys("Admin");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='password']"))).clear();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='password']")))
				.sendKeys("admin123");

		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))).click();

// Wait for dashboard to be visible before returning
		WebElement dashboard = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
		if (!dashboard.isDisplayed()) {
			throw new RuntimeException("Login failed — Dashboard not visible");
		}
	}

	/**
	 * Clicks the PIM menu (safe wrapper)
	 */
	public void navigateToPIM() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();
	}
}