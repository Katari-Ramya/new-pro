package Locators;

import java.net.http.WebSocket;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/** Verify the UserName TextField is Enabled on the WebPage or not (using Name-Locator)
 * */

public class LearnName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1.Open the Browser- Chrome

		WebDriver driver = new ChromeDriver();

		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate the Application Via Url

		driver.get("https://www.saucedemo.com/");

		// Verify the Page
		System.out.println("Title is:" + driver.getTitle());

		// 3.Identify the UserName TextFeild using-Name Locator and Store it

		WebElement element = driver.findElement(By.name("user-name"));

		// 4.Verify the UserName TextFeild is Enabled or not

		if (element.isEnabled()) {
			System.out.println("UserName Text field is Enabled: Test Pass");

		} else {
			System.out.println("UserName Text field is Enabled: Test Fail");

		}
		
		//5.Close the Browser
		driver.close();
	}

}
