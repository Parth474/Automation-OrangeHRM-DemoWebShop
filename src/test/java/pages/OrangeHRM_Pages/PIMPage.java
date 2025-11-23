package pages.OrangeHRM_Pages;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class PIMPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimBtn;

    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addBtn;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement searchEmpId;

    @FindBy(css = "button[type='submit']")
    private WebElement searchBtn;

    @FindBy(xpath = "//div[@role='row' and contains(@class,'oxd-table-row')]")
    private List<WebElement> rows;

    @FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill']")
    private WebElement dropDown;

    public PIMPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void goToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimBtn)).click();
    }

    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
    }

    public void expandSearchBoxIfNeeded() {
        try {
            if (dropDown.isDisplayed()) dropDown.click();
        } catch (Exception ignored) {}
    }

    public void searchEmployee(String id) {
        expandSearchBoxIfNeeded();
        wait.until(ExpectedConditions.visibilityOf(searchEmpId)).clear();
        searchEmpId.sendKeys(id);
        searchBtn.click();
    }

    public boolean verifyEmployeeInTable(String id) {
        wait.until(ExpectedConditions.visibilityOfAllElements(rows));
        for (WebElement row : rows) {
            if (row.getText().contains(id)) return true;
        }
        return false;
    }
}
