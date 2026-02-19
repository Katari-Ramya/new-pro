package AutomationProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop_ST1 {

	public static void main(String[] args) throws InterruptedException {

		// 1.1 Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Waiting Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 1.2 Navigate to the application via URL
		driver.get("https://demowebshop.tricentis.com/");

		// 2. Verify the Home page
		System.out.println("Page is : " + driver.getTitle());

		// 3. Identify the Element & Click on the Login link
		WebElement login_link = driver.findElement(By.partialLinkText("Log in"));
		login_link.click();

		// 4.Identify the Elements & Perform Login Action
		WebElement email_textfield = driver.findElement(By.id("Email"));
		WebElement password_textfield = driver.findElement(By.id("Password"));
		WebElement login_btn = driver.findElement(By.xpath("//input[@class='button-1 login-button']"));

		email_textfield.sendKeys("anuch8259@gmail.com");
		password_textfield.sendKeys("asm@0807");
		login_btn.click();

		// 5. Click on the Desktops link in the Computers category
		WebElement computers = driver
				.findElement(By.xpath("//ul[@class='top-menu']/li[2]/a[contains(text(), 'Computers')]"));
		computers.click();

		// 6. Identify the first product & Click on the First product
		WebElement desktop_link = driver.findElement(By.partialLinkText("Desktops"));
		desktop_link.click();

		WebElement first_pdt = driver.findElement(By.partialLinkText("Build your own cheap computer"));
		first_pdt.click();

		// 7. Click on Add To Cart button
		WebElement addtocart_btn = driver.findElement(By.id("add-to-cart-button-72"));
		addtocart_btn.click();

		// 8. Click on the Shopping Cart link
		WebElement shoppingcart_link = driver.findElement(By.partialLinkText("Shopping cart"));
		shoppingcart_link.click();

		// 9. Verify Shopping Cart page
		System.out.println("Shopping cart page is verified : " + driver.getTitle());

		// 10. Identify the selection of Terms of service Check box &
		WebElement termsofservice_checkbox = driver.findElement(By.id("termsofservice"));

		// 11. Click on the Checkbox"
		termsofservice_checkbox.click();

		// 12.Click on the Checkout button
		WebElement checkout_btn = driver.findElement(By.id("checkout"));
		checkout_btn.click();

		// 13 Click on Continue button in Billing address
		WebElement billing_continuebtn = driver.findElement(By.xpath("//input[@onclick='Billing.save()']"));
		billing_continuebtn.click();

		// 14. Click on Continue button in shipping address
		WebElement shipping_continuebtn = driver.findElement(By.xpath("//input[@onclick='Shipping.save()']"));
		shipping_continuebtn.click();
		Thread.sleep(3000);

		// 15. Check the Shipping Method radio button selection
		WebElement shipping_radio = driver.findElement(By.id("shippingoption_0"));
		System.out.println("Ground radio button is selected : " + shipping_radio.isSelected());

		// 16. Click on Continue button in Shipping Method
		Thread.sleep(3000);
		WebElement shipmethod_continuebtn = driver.findElement(By.xpath("//input[@onclick='ShippingMethod.save()']"));
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		// wait.until(ExpectedConditions.elementToBeClickable(By.id("//input[@onclick='ShippingMethod.save()']")));
		shipmethod_continuebtn.click();

		// 17. Check the Payment Method radio button selecton
		WebElement cod_radio = driver.findElement(By.id("paymentmethod_0"));
		System.out.println("Ground radio button is selected : " + cod_radio.isSelected());

		// 18. Click on Continue button in Payment Information
		WebElement payment_continuebtn = driver.findElement(By.xpath("//input[@onclick='PaymentMethod.save()']"));
		payment_continuebtn.click();

		// 19. Click on Continue button in Payment Method
		WebElement paymentinfo_continuebtn = driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']"));
		paymentinfo_continuebtn.click();

		// 20 Check the Confirm order
		System.out.println("Confirm order page verified");

		// 21 Click on Confirm button
		WebElement confirm_btn = driver.findElement(By.xpath("//input[@onclick='ConfirmOrder.save()']"));
		confirm_btn.click();

		// 22. Verify Thank You Page
		System.out.println("Thank you page is verified : " + driver.getTitle());

		// 23. Click on Continue button in Thank You page
		WebElement continue_btn = driver.findElement(By.xpath("//input[@onclick='ShippingMethod.save()']"));
		continue_btn.click();

		// 24. Click on "Log Out" link
		WebElement logout_btn = driver.findElement(By.partialLinkText("Log out"));
		logout_btn.click();
		System.out.println("Execution Completed");

	}

}
