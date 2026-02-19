package Locators;

import java.util.Scanner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScannerXpath {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.saucedemo.com/");
		System.out.println("Title is: " + driver.getTitle());

		WebElement usernameField = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		WebElement passwordField = driver.findElement(By.xpath("//input[@name='password']"));
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Login']"));

		if (usernameField.isDisplayed() && usernameField.isEnabled() && passwordField.isDisplayed()
				&& passwordField.isEnabled() && loginButton.isDisplayed() && loginButton.isEnabled()) {
			System.out.println("element Is Verified : It is Displayed ");
			System.out.println("element Is Verified : It is Enabled ");

		} else {
			System.out.println("element Is Verified : It is Not Displayed ");
			System.out.println("element Is Verified : It is Not Enabled ");

			driver.quit();
			return;
		}

		usernameField.sendKeys("standard_user");
		passwordField.sendKeys("secret_sauce");
		loginButton.click();

		// Product options
		String[] productXpaths = { "//div[text()='Sauce Labs Backpack']", "//div[text()='Sauce Labs Bike Light']",
				"//div[text()='Sauce Labs Bolt T-Shirt']", "//div[text()='Sauce Labs Fleece Jacket']",
				"//div[text()='Sauce Labs Onesie']", "//div[text()='Test.allTheThings() T-Shirt (Red)']" };

		
		  Scanner sc = new Scanner(System.in); 
		  int choice = 0;
		  
		  while (choice < 1 || choice > 6) {
		  System.out.print("Enter product number (1 to 6): "); 
		  choice = sc.nextInt();
		  if (choice < 1 || choice > 6) {
		  System.out.println("Invalid input! Please try again.");
		  }
		  } 
		  WebElement product = driver.findElement(By.xpath(productXpaths[choice - 1]));
		  System.out.println("Selected Product Name: " + product.getText());
		  
		  driver.quit();
		 

			/*
			 * Scanner sc = new Scanner(System.in);
			 * System.out.print("Enter product number (1 to 6): "); int choice =
			 * sc.nextInt();
			 * 
			 * if (choice >= 1 && choice <= 6) { WebElement product =
			 * driver.findElement(By.xpath(productXpaths[choice - 1]));
			 * System.out.println("Selected Product Name: " + product.getText()); } else {
			 * System.out.println("Invalid input! Please enter a number between 1 and 6.");
			 * } driver.quit();
			 */
	}
}
