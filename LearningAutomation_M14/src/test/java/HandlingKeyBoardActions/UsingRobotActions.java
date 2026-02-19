package HandlingKeyBoardActions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRobotActions {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub

		// 1.Open the Browser
		WebDriver driver = new ChromeDriver();
		// 2.Navigate to the Application via Url
		driver.get("https://demowebshop.tricentis.com/");

		// Identify Search Box Text Feild by Uisng Locator --> Id
		WebElement search_Box = driver.findElement(By.id("small-searchterms"));
		search_Box.click();

		// Create an Object for robot Class
		Robot obj = new Robot();

		obj.keyPress(KeyEvent.VK_C);
		obj.keyRelease(KeyEvent.VK_C);

		obj.keyPress(KeyEvent.VK_O);
		obj.keyRelease(KeyEvent.VK_O);

		obj.keyPress(KeyEvent.VK_M);
		obj.keyRelease(KeyEvent.VK_M);

		obj.keyPress(KeyEvent.VK_P);
		obj.keyRelease(KeyEvent.VK_P);

		obj.keyPress(KeyEvent.VK_U);
		obj.keyRelease(KeyEvent.VK_U);

		obj.keyPress(KeyEvent.VK_T);
		obj.keyRelease(KeyEvent.VK_T);

		obj.keyPress(KeyEvent.VK_E);
		obj.keyRelease(KeyEvent.VK_E);

		obj.keyPress(KeyEvent.VK_R);
		obj.keyRelease(KeyEvent.VK_R);

		// Identify the Search Box Button by using Locator --> Xpath
		WebElement search_Btn = driver.findElement(By.xpath("//input[@type='submit']"));
		search_Btn.click();

		// Close the Browser
		driver.close();

	}

}
