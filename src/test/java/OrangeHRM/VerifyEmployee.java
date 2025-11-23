package OrangeHRM;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VerifyEmployee extends BaseTest {
//    protected String newID = "0427";
    Random random = new Random();
    int idNumber = 1000 + random.nextInt(9000);  // ensures number between 1000–9999
    String id = String.valueOf(idNumber);

    // ✅ Add Employee Method
    public void addEmployee() throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='First Name']"))).sendKeys("Parth");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Middle Name']"))).sendKeys("Satish");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Last Name']"))).sendKeys("Dangre");

        WebElement idInputBox = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
        Thread.sleep(500);

        // Properly clear default ID value
        idInputBox.sendKeys(Keys.CONTROL + "a");
        idInputBox.sendKeys(Keys.DELETE);

        idInputBox.sendKeys(id);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(4000);
    }


    // ✅ Main Test
    @Test(priority = 1)
    public void addAndVerifyEmployee() throws InterruptedException {
        loginWithValidCredentials();

        // Step 1: Go to PIM
        WebElement pimBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimBtn.click();

        // Step 2: Add new employee
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Add ']"))).click();
        addEmployee();

        // Step 3: Return to PIM
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();

        // Step 4: Expand details filter if collapsed
        try {
            WebElement downArrow = driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill']"));
            if (downArrow.isDisplayed()) {
                downArrow.click();
            }
        } catch (Exception e) {
            // Already open — safe to ignore
        }

        // Step 5: Search by employee ID
        WebElement searchId = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")));
        searchId.clear();
        
//        StringBuilder sb = new StringBuilder(id); // adding id to newID -> 1234 = 04271234
//        sb.append(id);
//        id = sb.toString();
        
        searchId.sendKeys(id);

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(5000);
        // Step 6: Verify employee appears in the results
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//div[@role='row' and contains(@class,'oxd-table-row')]")));

        boolean found = false;
        for (WebElement row : rows) {
            String text = row.getText();
            if (text.contains(id)) {
                found = true;
                break;
            }
        }

        // Step 7: Assertion
        Assert.assertTrue(found, "❌ Employee with ID " + id + " was not found in search results.");
        System.out.println("✅ Employee added and verified successfully!");
    }
}
