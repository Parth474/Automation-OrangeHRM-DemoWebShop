package DemoWebShop_Tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;


public class CheckoutFlow extends BaseClass {
	
	String registeredEmail = "parth" + System.currentTimeMillis() + "@gmail.com";
	
	@Test(priority=1)
	public void Login() {

        driver.findElement(By.xpath("//a[@class='ico-register']")).click();
        driver.findElement(By.xpath("//input[@value='M']")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Nick");
        driver.findElement(By.id("LastName")).sendKeys("Jones");
        driver.findElement(By.id("Email")).sendKeys(registeredEmail);
        driver.findElement(By.name("Password")).sendKeys("temp123");
        driver.findElement(By.name("ConfirmPassword")).sendKeys("temp123");
        driver.findElement(By.id("register-button")).click();

        // Logging after registration
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-logout")));
        logout.click();

        // Login again
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.ico-login"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email"))).sendKeys(registeredEmail);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Password"))).sendKeys("temp123");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        // Assert login success
        WebElement dashboardEmail = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@href='/customer/info'])[1]"))
        );
        Assert.assertEquals(registeredEmail, dashboardEmail.getText(), "Login email does not match");
	}
	
	@Test(priority=2)
	public void ProducttoCart() throws InterruptedException {
		driver.findElement(By.xpath("(//a[contains(text(), 'Apparel & Shoes')])[1]")).click();

        Select sel = new Select(driver.findElement(By.id("products-orderby")));
        sel.selectByVisibleText("Price: Low to High");

        List<WebElement> products = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".item-box"))
        );

        Assert.assertTrue(products.size() > 0, "No products found!");

        WebElement firstProduct = products.get(0);
        String firstProductName = firstProduct.findElement(By.cssSelector("h2.product-title a")).getText();
        System.out.println("First product (Low to High): " + firstProductName);

        // Try clicking Add to cart
        firstProduct.findElement(By.cssSelector("input[value='Add to cart']")).click();
        
        Thread.sleep(5000);
	}
	
	@Test(priority = 3)
	public void CheckOut() {

	    // Go to Cart
	    driver.findElement(By.xpath("(//a[@class='ico-cart'])[1]")).click();

	    // Accept Terms of Service
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("termsofservice"))).click();

	    // Click Checkout
	    driver.findElement(By.id("checkout")).click();

	    // --- BILLING ADDRESS ---
	    boolean isBillingDropdownPresent = !driver.findElements(By.id("billing-address-select")).isEmpty();

	    if (isBillingDropdownPresent) {
	        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("billing-address-select")));
	        Select billingAddressSelect = new Select(dropdown);
	        String selectedOption = billingAddressSelect.getFirstSelectedOption().getText();

	        if (selectedOption.contains("New Address")) {
	            fillBillingAddress();
	        }
	    } else {
	        fillBillingAddress();
	    }

	    // Click Next after billing address
	    WebElement billingNext = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("(//input[@class='button-1 new-address-next-step-button'])[1]")));
	    billingNext.click();
	    
	    
	    // Click next on shipping address
	    WebElement shippingNext = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//input[@class='button-1 new-address-next-step-button'])[2]")));
	    shippingNext.click();
		    
	    // --- SHIPPING METHOD ---
	    // Wait for shipping method section to appear first
	    WebElement shippingSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.cssSelector("div.section.shipping-method")));
	    
	    // Then select shipping option
	    WebElement shippingOption = shippingSection.findElement(By.id("shippingoption_0"));
	    wait.until(ExpectedConditions.elementToBeClickable(shippingOption)).click();

	    driver.findElement(By.cssSelector("input.button-1.shipping-method-next-step-button")).click();

	    // --- PAYMENT METHOD ---
	    WebElement paymentSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.cssSelector("div.section.payment-method")));
	    WebElement paymentOption = paymentSection.findElement(By.id("paymentmethod_0"));
	    wait.until(ExpectedConditions.elementToBeClickable(paymentOption)).click();
	    driver.findElement(By.cssSelector("input.button-1.payment-method-next-step-button")).click();

	    // --- PAYMENT INFORMATION ---
	    WebElement paymentInfoSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.cssSelector("div.section.payment-info")));
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.cssSelector("input.button-1.payment-info-next-step-button"))).click();

	    // --- CONFIRM ORDER ---
	    WebElement confirmSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.cssSelector("div.section.confirm-order")));
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.cssSelector("input.button-1.confirm-order-next-step-button"))).click();

	    // --- ASSERT ORDER SUCCESS ---
	    WebElement confirmationMessage = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".section.order-completed")));
	    String successText = confirmationMessage.getText();
	    System.out.println("Order Status: " + successText);
	    Assert.assertTrue(successText.contains("Your order has been successfully processed!"), "Order not completed successfully");

	    // --- LOGOUT ---
	    wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-logout"))).click();
	}

	
	private void fillBillingAddress() {
		driver.findElement(By.id("BillingNewAddress_FirstName")).clear();
	    driver.findElement(By.id("BillingNewAddress_FirstName")).sendKeys("Nick");

	    driver.findElement(By.id("BillingNewAddress_LastName")).clear();
	    driver.findElement(By.id("BillingNewAddress_LastName")).sendKeys("Jones");

	    String billingEmail = "nickbilling" + System.currentTimeMillis() + "@gmail.com";
	    WebElement emailField = driver.findElement(By.id("BillingNewAddress_Email"));
	    emailField.clear();
	    emailField.sendKeys(billingEmail);

	    new Select(driver.findElement(By.id("BillingNewAddress_CountryId"))).selectByVisibleText("India");
	    driver.findElement(By.id("BillingNewAddress_City")).clear();
	    driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Amravati");

	    driver.findElement(By.id("BillingNewAddress_Address1")).clear();
	    driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("Main Road, Rajapeth");

	    driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).clear();
	    driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("444605");

	    driver.findElement(By.id("BillingNewAddress_PhoneNumber")).clear();
	    driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9999999999");

	}

}
