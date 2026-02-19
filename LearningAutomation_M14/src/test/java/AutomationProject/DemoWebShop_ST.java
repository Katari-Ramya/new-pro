package AutomationProject;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DemoWebShop_ST {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Enter the Gender:");
		Scanner sc = new Scanner(System.in);
		String genderInput = sc.nextLine();

		// 1.Open the Browser
		WebDriver driver = new ChromeDriver();

		// 1.5 maximize the Browser
		driver.manage().window().maximize();

		// 2.Navigate to the Application via Url
		driver.get("https://demowebshop.tricentis.com/");

		// 3.Verify the Home Page

		// 4.Create an account By using Register Link
		WebElement Register_link = driver.findElement(By.linkText("Register"));
		Register_link.click();

		// 5.Verify the Registration Page
		// Identify the Gender(Male/Female)
		WebElement gender = driver.findElement(By.xpath("//label[text()='Gender:']"));

		if (genderInput.equals("male")) {
			driver.findElement(By.xpath("//input[@id='gender-male']")).click();
			System.out.println("Male selected");
		} else if (genderInput.equals("female")) {
			driver.findElement(By.xpath("//input[@id='gender-female']")).click();
			System.out.println("Female selected");
		} else {
			System.out.println("Invalid gender input! Please enter Male or Female.");
		}

		// Identify the FirstName Text Feild Perform Action
		WebElement firstname_textfeild = driver.findElement(By.xpath("//input[@name='FirstName']"));
		firstname_textfeild.sendKeys("Katari");

		// Identify the LasttName Text Feild Perform Action
		WebElement lastname_textfeild = driver.findElement(By.xpath("//input[@name='LastName']"));
		lastname_textfeild.sendKeys("Ramya");

		// Identify the Email Text feild Perform Action
		WebElement email_textfeild = driver.findElement(By.xpath("//input[@name='Email']"));
		email_textfeild.sendKeys("Katariramya68@gmail.com");

		// Identify the Password Text feild Perform Action

		WebElement password_textfeild = driver.findElement(By.xpath("//input[@name='Password']"));
		password_textfeild.sendKeys("Ramya@467");

		// Identify the Confirm Password Text feild and Perform Action

		WebElement ConfirmPassword_textfeild = driver.findElement(By.xpath("//input[@name='ConfirmPassword']"));
		ConfirmPassword_textfeild.sendKeys("Ramya@467");

		WebElement registerBtn = driver.findElement(By.id("register-button"));
		registerBtn.click();

		WebElement continueBtn = driver.findElement(By.xpath("//input[@class='button-1 register-continue-button']"));
		continueBtn.click();

		// Step 1: Locate the top-level menu: Computers
		WebElement computersMenu = driver.findElement(By.xpath("//ul[@class='top-menu']//a[contains(text(),'Computers')]"));

		// Step 2: Locate the submenu: Desktops
		WebElement desktopsSubmenu = driver.findElement(By.xpath("//ul[@class='top-menu']//a[contains(text(),'Desktops')]"));

		// Step 3: Perform combined hover and click
		Actions action = new Actions(driver);
		action.moveToElement(computersMenu).moveToElement(desktopsSubmenu).click().build().perform();

		WebElement Product = driver.findElement(By.linkText("Build your own cheap computer"));
		Product.click();

		WebElement AddToCart_btn = driver.findElement(By.xpath("//input[@class='button-1 add-to-cart-button']"));
		AddToCart_btn.click();

		WebElement Shopping_cart_link = driver.findElement(By.xpath("//span[text()='Shopping cart']"));
		Shopping_cart_link.click();

		WebElement Dropdown = driver.findElement(By.xpath("//select[@class='country-input']"));
		// 5.Create an Object for Select class and pass the DropDown

		Select text = new Select(Dropdown);
		WebElement select_option = driver.findElement(By.xpath("//option[text()='India']"));
		select_option.click();
		if (text.equals(select_option)) {

			System.out.println("Drop Down is Multiple");

		} else {
			System.out.println("Drop Down is Single");

		}

		WebElement check_box = driver.findElement(By.xpath("//input[@name='termsofservice']"));
		check_box.click();

		WebElement check_out = driver.findElement(By.xpath("//button[@type='submit']"));
		check_out.click();

		WebElement Dropdown1 = driver.findElement(By.xpath("//select[@name='BillingNewAddress.CountryId']"));

		Select billingCountrySelect = new Select(Dropdown1);
		billingCountrySelect.selectByVisibleText("India");

		WebElement city_textfeild = driver.findElement(By.xpath("//input[@name='BillingNewAddress.City']"));
		city_textfeild.sendKeys("Guntur");

		WebElement Add1_textfeild = driver.findElement(By.xpath("//input[@name='BillingNewAddress.Address1']"));
		Add1_textfeild.sendKeys("34-5-209,Sarada Colony 6th Lane");

		
		WebElement zip_textfeild = driver.findElement(By.xpath("//input[@name='BillingNewAddress.ZipPostalCode']"));
		zip_textfeild.sendKeys("522002");

		WebElement PhNo_textfeild = driver.findElement(By.xpath("//input[@name='BillingNewAddress.PhoneNumber']"));
		PhNo_textfeild.sendKeys("7386273494");

		WebElement Continue_btn = driver.findElement(By.xpath("//input[@onclick='Billing.save()']"));
		Continue_btn.click();

		/*
		 * Thread.sleep(3000);
		 * 
		 * // Accept shipping address checkbox if present (may be optional) WebElement
		 * CheckBox = driver.findElement(By.xpath("//input[@type='checkbox']"));
		 * CheckBox.click();
		 */

		Thread.sleep(5000);

//		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// Click Continue for Shipping Method
		WebElement Continue_btn1 = driver.findElement(By.xpath("//input[@onclick='Shipping.save()']"));
		Continue_btn1.click();

		Thread.sleep(3000);

		// Select shipping method
		WebElement Next_day_air = driver.findElement(By.xpath("//input[@value='Next Day Air___Shipping.FixedRate']"));
		Next_day_air.click();

		// Continue after shipping method
		WebElement Continue_btn2 = driver.findElement(By.xpath("//input[@onclick='ShippingMethod.save()']"));
		Continue_btn2.click();

		Thread.sleep(3000);

		// Select payment method: Cash on Delivery
		WebElement CashOnDelivery_btn = driver.findElement(By.xpath("//input[@value='Payments.CashOnDelivery']"));
		CashOnDelivery_btn.click();

		// Continue to payment info
		WebElement Continue_btn3 = driver.findElement(By.xpath("//input[@onclick='PaymentMethod.save()']"));
		Continue_btn3.click();
		Thread.sleep(3000);

		// Continue payment info (COD may not show details, so just continue)
		WebElement Continue_btn4 = driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']"));
		Continue_btn4.click();

		Thread.sleep(3000);

		// Confirm Order
		WebElement Confirm_btn = driver.findElement(By.xpath("//input[@onclick='ConfirmOrder.save()']"));
		Confirm_btn.click();

		WebElement Continue_btn5 = driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']"));
		Continue_btn5.click();

		Thread.sleep(3000);

	}

}
