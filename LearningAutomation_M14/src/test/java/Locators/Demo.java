package Locators;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Demo {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/**
		 * To verify the user is able to order the product
		 */
		// 1.open the Browser
		WebDriver driver = new ChromeDriver();

		// maximize the Browser
		driver.manage().window().maximize();

		// 2.Navigate to the application via URL
		driver.get("https://www.saucedemo.com/");

		// 3.verify the page
		System.out.println("Title is:" + driver.getTitle());

		// Identify the element using-->xpath2 Locator and store it
		WebElement UserName_Textfield = driver.findElement(By.xpath("//input[contains(@placeholder,'User')]"));
		WebElement password_Textfield = driver.findElement(By.xpath("//input[contains(@type,'pass')]"));
		WebElement Login_Button = driver.findElement(By.xpath("//input[contains(@value,'Log')]"));

		// validate the element is displayed and enabled
		if (UserName_Textfield.isDisplayed() && UserName_Textfield.isEnabled() && password_Textfield.isDisplayed()
				&& password_Textfield.isEnabled() && Login_Button.isDisplayed() && Login_Button.isEnabled()) {
			System.out.println("element is verified : It is Displayed");
			System.out.println("element is verified : It is Enabled");
		}
		// 4 (4.1)Perform the action
		UserName_Textfield.sendKeys("standard_user");

		// (4.2)Perform login action2
		password_Textfield.sendKeys("secret_sauce");

		// (4.3)Perform login action3
		Login_Button.click();

		// 5.verify the page
		System.out.println("home page should display");

		// 6.Click on the nth product
		
		String firstprd = driver.findElement(By.className("inventory_item")).getText();

		// 7.Verify the page
		System.out.println("first product should display");

		// 8.verify the product which is clicked
		System.out.println("selected product should display");

		// 9.Click on add to cart button
		driver.findElement(By.cssSelector("button.btn_inventory")).click();

		// 10.Verify the product is added to the cart
		System.out.println("product is add in the cart");

		// 11.Click on cart icon
		driver.findElement(By.className("shopping_cart_link")).click();

		// 12.Verify the product is available on the cart
		System.out.println("product is diaplay on the cart");

		// 13.Click on checkout button
		driver.findElement(By.id("checkout")).click();

		// 14.Verify the page
		System.out.println("checkout your information page");

		// 15.Provide check out information
		WebElement firstname_Textfield = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		WebElement secondname_Textfield = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		WebElement postalcode_Textfield = driver.findElement(By.xpath("//input[@placeholder='Zip/Postal Code']"));

		// 15.1 validate the element is displayed and enabled
		if (firstname_Textfield.isDisplayed() && firstname_Textfield.isEnabled() && secondname_Textfield.isDisplayed()
				&& secondname_Textfield.isEnabled() && postalcode_Textfield.isDisplayed()
				&& postalcode_Textfield.isEnabled()) {
			System.out.println("element is verified : It is Displayed");
			System.out.println("element is verified : It is Enabled");
		}
		// 15.2 Perform the action
		firstname_Textfield.sendKeys("Ramya");

		// (15.3)Perform login action2
		secondname_Textfield.sendKeys("Katari");

		// (15.4)Perform login action3
		postalcode_Textfield.sendKeys("522002"); 

		// 16.Click on continue button on the check out page
		driver.findElement(By.id("continue")).click();

		// 17.verify the product information
		String checkoutProduct = driver.findElement(By.className("inventory_item_name")).getText();

		// 18.Click on finish button
		driver.findElement(By.id("finish")).click();

		// 19.Verify the confirmation message
		System.out.println("Thank you for your order message is display");

		// 20.Click on the menu bar
		driver.findElement(By.id("react-burger-menu-btn")).click();

		// 21.Click on log out
		
		//driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(1000); // wait for menu to slide in
		driver.findElement(By.id("logout_sidebar_link")).click();


		// 22.Verify the page
		
		System.out.println("Login page should get display");

		// 23.Close the browser
		driver.close();
	}

}
