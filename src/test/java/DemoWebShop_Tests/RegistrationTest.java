package DemoWebShop_Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RegistrationTest {
	WebDriver driver;
	WebDriverWait wait;
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	// Register with valid details
	@Test(priority=1)
	public void registration() {
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		driver.findElement(By.xpath("//input[@value='M']")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Nick");
		driver.findElement(By.id("LastName")).sendKeys("Jones");
		driver.findElement(By.id("Email")).sendKeys("temp1@gmail.com");
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Temp123");
		driver.findElement(By.xpath("//input[@name='ConfirmPassword']")).sendKeys("Temp123");
		
		driver.findElement(By.id("register-button")).click();
	}
	
	// Register with already registered email address
	@Test(priority=2)
	public void reRegisted() {
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		driver.findElement(By.xpath("//input[@value='M']")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Nick");
		driver.findElement(By.id("LastName")).sendKeys("Jones");
		driver.findElement(By.id("Email")).sendKeys("temp1@gmail.com");
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Temp123");
		driver.findElement(By.xpath("//input[@name='ConfirmPassword']")).sendKeys("Temp123");
		driver.findElement(By.id("register-button")).click();
		
		WebElement RegisteredError = driver.findElement(By.xpath("//*[contains(text(), 'email already exist')]"));
		Assert.assertTrue(RegisteredError.isDisplayed(), "Email Error Displayed!!");
	}
	
	@AfterClass
	public void exit() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
