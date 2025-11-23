package pages.OrangeHRM_Pages;

import java.util.Random;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class AddEmployeePage {

    private WebDriver driver;
    private WebDriverWait wait;

    Random random = new Random();
    public String generatedId = String.valueOf(1000 + random.nextInt(9000));

    @FindBy(xpath = "//input[@placeholder='First Name']")
    private WebElement firstName;

    @FindBy(xpath = "//input[@placeholder='Middle Name']")
    private WebElement middleName;

    @FindBy(xpath = "//input[@placeholder='Last Name']")
    private WebElement lastName;

    @FindBy(xpath = "//label[text()='Employee Id']/following::input[1]")
    private WebElement idBox;


    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveBtn;

    public AddEmployeePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public String addEmployeeDetails() throws Exception {

        wait.until(ExpectedConditions.visibilityOf(firstName)).sendKeys("Parth");
        middleName.sendKeys("Satish");
        lastName.sendKeys("Dangre");

        idBox.sendKeys(Keys.CONTROL + "a");
        idBox.sendKeys(Keys.DELETE);
        idBox.sendKeys(generatedId);

        saveBtn.click();

        Thread.sleep(3000);
        return generatedId;
    }
}
