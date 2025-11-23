package OrangeHRM;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class VerifyLeave extends BaseTest {

    @Test(priority = 1)
    public void applyLeaveAsEmployee() throws InterruptedException {
        loginWithValidCredentials();

        // Go to Leave → Apply
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Leave']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Apply']"))).click();
        Thread.sleep(3000);

        Thread.sleep(3000);

        // Check if the 'No Leave Types with Leave Balance' message is visible
        if (driver.findElements(By.xpath("//p[text()='No Leave Types with Leave Balance']")).size() > 0) {
            WebElement noLeaveMsg = driver.findElement(By.xpath("//p[text()='No Leave Types with Leave Balance']"));
            if (noLeaveMsg.isDisplayed()) {
                System.out.println("INFO: " + noLeaveMsg.getText());
                throw new SkipException("Skipping test as there are no leave types available.");
            }
        } else {
            System.out.println("No 'No Leave Types' message found — proceeding with leave application...");
        }


        // Continue only if the fields are present
        WebElement leaveType = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")));
        leaveType.click();

        // Try selecting available leave types dynamically
        try {
            driver.findElement(By.xpath("//span[contains(text(),'Personal')]")).click();
            System.out.println("Selected: Personal Leave Type");
        } catch (Exception e1) {
            try {
                driver.findElement(By.xpath("//span[contains(text(),'Vacation')]")).click();
                System.out.println("Selected: Vacation Leave Type");
            } catch (Exception e2) {
                driver.findElement(By.xpath("//div[@role='listbox']//span[1]")).click();
                System.out.println("Selected: Default First Option Leave Type");
            }
        }

        // Select from and to dates
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDate currentDate = LocalDate.now();
        LocalDate fromDateValue = currentDate.plusDays(1);
        LocalDate toDateValue = fromDateValue.plusDays(2);

        String fromDateStr = fromDateValue.format(formatter);
        String toDateStr = toDateValue.format(formatter);

        WebElement fromDate = driver.findElement(By.xpath("//label[text()='From Date']/following::input[1]"));
        fromDate.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        fromDate.sendKeys(Keys.BACK_SPACE);
        fromDate.sendKeys(fromDateStr);
        fromDate.sendKeys(Keys.TAB);

        WebElement toDate = driver.findElement(By.xpath("//label[text()='To Date']/following::input[1]"));
        toDate.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        toDate.sendKeys(Keys.BACK_SPACE);
        toDate.sendKeys(toDateStr);
        toDate.sendKeys(Keys.TAB);

        // Add comment and apply
        driver.findElement(By.tagName("textarea")).sendKeys("Applying for one day leave");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[normalize-space()='Apply']")).click();

        // Verify success message
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Successfully Saved')]")));  
        Assert.assertTrue(successMsg.isDisplayed(), "Leave apply success message not visible!");
    }
}
