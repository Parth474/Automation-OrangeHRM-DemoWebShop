package OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidEmployee extends BaseTest{
	
	@Test(priority=1)
	public void SearchNonExistEmp() {
		loginWithValidCredentials();
		
		WebElement pimBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimBtn.click();
        
        try {
        	WebElement downArrow = driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill']"));
        	if(downArrow.isDisplayed()) {
        		downArrow.click();
        	}
        }catch(Exception e) {
        	
        }
        
        WebElement searchId = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")));
        searchId.clear();
        
        searchId.sendKeys("2343");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        WebElement noRecordText = driver.findElement(By.xpath("//*[text()='No Records Found']"));
        
        Assert.assertEquals(noRecordText.getText(), "No Records Found");
	}
}
