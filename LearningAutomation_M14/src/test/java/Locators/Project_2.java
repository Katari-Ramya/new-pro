package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Project_2 {
	public static void main(String[] args) throws InterruptedException {
		// Open the Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Navigate to the application
		driver.get("https://www.saucedemo.com/");
		System.out.println("Title is: " + driver.getTitle());

		// Login
		WebElement username = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Login']"));

		username.sendKeys("standard_user");
		password.sendKeys("secret_sauce");
		loginButton.click();

		System.out.println("Home page should display");

		// Click on Add to Cart for the 1st product
		WebElement addToCartBtn = driver.findElement(By.xpath("(//button[text()='Add to cart'])[1]"));
		addToCartBtn.click();
		System.out.println("Product is added to the cart");

		// Click on cart icon
		driver.findElement(By.className("shopping_cart_link")).click();
		System.out.println("Product is displayed in the cart");

		// Click on checkout button
		driver.findElement(By.id("checkout")).click();
		System.out.println("Checkout your information page");

		// Fill in checkout details
		driver.findElement(By.id("first-name")).sendKeys("Ramya");
		driver.findElement(By.id("last-name")).sendKeys("Katari");
		driver.findElement(By.id("postal-code")).sendKeys("522002");

		// Continue checkout
		driver.findElement(By.id("continue")).click();

		// Get product name
		String checkoutProduct = driver.findElement(By.className("inventory_item_name")).getText();
		System.out.println("Product at checkout: " + checkoutProduct);

		// Click Finish
		driver.findElement(By.id("finish")).click();
		System.out.println("Thank you for your order message should display");

		// Logout properly
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(1000); // wait for menu to slide in
		driver.findElement(By.id("logout_sidebar_link")).click();

		System.out.println("Login page should display");

		// Close the browser
		//driver.close();
	}
}
