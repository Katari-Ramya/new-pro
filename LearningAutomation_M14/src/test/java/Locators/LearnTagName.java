package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/** Verify the TagName is Displayed and Enabled */

public class LearnTagName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1.Open the Browser - Chrome

		WebDriver driver = new ChromeDriver();

		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate the Application via Url

		driver.get("https://www.google.com/");

		// Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 3.Identify the Element --> Using TagName and Store it

		WebElement element = driver.findElement(By.tagName("textarea"));

		// 4.Verify the Element --> Displayed and Enabled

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
