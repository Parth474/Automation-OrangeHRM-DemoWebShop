package OrangeHRM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class deleteEmpAndVerify extends BaseTest {
	protected String id;

	@Test(priority = 1)
	public void DeleteVerify() throws InterruptedException {

		loginWithValidCredentials();

		WebElement pimBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
		pimBtn.click();

		// locate actual data rows
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));

		if (rows.isEmpty()) {
			throw new RuntimeException("No employee rows found!");
		}

		WebElement emp = rows.get(0); // first data row

		// fetch employee ID
		List<WebElement> cells = emp.findElements(By.xpath(".//div[@role='cell']"));
		id = cells.get(1).getText().trim();
		System.out.println("Deleting ID: " + id);

		// delete
		WebElement deleteBtn = emp.findElement(By.xpath(".//button[contains(@class,'oxd-icon-button')][2]"));
		deleteBtn.click();

		WebElement confirmBtn = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Yes, Delete']")));
		confirmBtn.click();

		// go to PIM again
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();

		// search deleted employee
		WebElement searchId = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text()='Employee Id']/following::input[1]")));
		searchId.clear();
		searchId.sendKeys(id);

		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
//		Thread.sleep(900000);

		// WAIT for toast notification (actual no-record message)
		By toastMessageLocator = By.xpath("//p[text()='No Records Found']");

		WebElement toastMessage = wait.until(
				ExpectedConditions.visibilityOfElementLocated(toastMessageLocator)
		);

		Assert.assertTrue(toastMessage.isDisplayed(),
				"Employee still exists! No Records Found toast not displayed.");

		System.out.println("Employee " + id + " successfully deleted and verified.");
	}
}
