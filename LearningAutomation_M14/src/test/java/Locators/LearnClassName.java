package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/** Verify the Login Button is Displayed and Enabled */

public class LearnClassName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1. Open the Browser - Chrome

		WebDriver driver = new ChromeDriver();

		
		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate the Application via Url
		

		driver.get("https://www.saucedemo.com/");

		// Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 3.Identify the Login button  by using - className Locator and store it

		WebElement element = driver.findElement(By.className("submit-button"));

		// 4.Verify the element--> Displayed and Enabled

		if (element.isDisplayed() && element.isEnabled()) {
			System.out.println("element Is Verified : It is Displayed ");
			System.out.println("element Is Verified : It is Enabled ");

		} else {
			System.out.println("element Is Verified : It is Not Displayed ");
			System.out.println("element Is Verified : It is Not Enabled ");

		}

		// 5.close the Browser
		driver.close();

	}

}
