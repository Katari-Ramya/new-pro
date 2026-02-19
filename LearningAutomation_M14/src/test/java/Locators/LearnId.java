package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

/** Verify UserName TextField is Displayed or Not */

public class LearnId {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Open the Browser - Edge
		
		WebDriver driver = new EdgeDriver();
		
		//2.Navigate the Application via Url
		
		driver.get("https://www.saucedemo.com/");
		
		//driver.findElement(By.id("user-name"));
		
		//3. Identify the UserName TextField using Locator - [id] & Store it
		WebElement element=driver.findElement(By.id("user-name"));
		//4.Validate the Username TextField is Displayed or not		
	    if (element.isDisplayed()) {
	    	System.out.println("Test Pass");
			
		} else {
			System.out.println("Test Fail");
			

		}		
		
		//driver.close();
	    driver.close();
		

	}

}
