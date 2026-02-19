package Locators;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/**
 * Verify the User is Able to Login with Valid Credentials
 *  Identify using --> CssSelector
 *  Validate --> UserName,Password
 *  Validate  --> Login Button
 *  */

public class LearnCssSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1.Open the Browser - Chrome

		WebDriver driver = new ChromeDriver();

		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate the Application via Url

		driver.get("https://www.saucedemo.com/");

		// Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 3.Identify the Element using - CssSelector Locator and Store it

		WebElement element1 = driver.findElement(By.cssSelector("input[placeholder='Username']"));
		WebElement element2 = driver.findElement(By.cssSelector("input[type='password']"));
		WebElement element3 = driver.findElement(By.cssSelector("input[data-test='login-button']"));

		// 4.Validate the Element Is Displayed and Is Enabled

		if (element1.isDisplayed() && element1.isEnabled() && element2.isDisplayed() && element2.isEnabled()
				&& element3.isDisplayed() && element3.isEnabled()) {
			System.out.println("element Is Verified : It is Displayed ");
			System.out.println("element Is Verified : It is Enabled ");

		} else {
			System.out.println("element Is Verified : It is Not Displayed ");
			System.out.println("element Is Verified : It is Not Enabled ");

		}

		// 5.Perform Login Action

		element1.sendKeys("standard_user");
		element2.sendKeys("secret_sauce");
		element3.click();

		// 6.Close the Browser

		
		
		driver.close();

	}

}
