package HandlingKeyBoardActions;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingActionsClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		// 1.Open the Browser
		WebDriver driver = new ChromeDriver();
		// 2.Navigate to the Application via Url
		driver.get("https://demowebshop.tricentis.com/");
		
		//Create an object for Action Class
		Actions obj = new Actions(driver);
		
		obj.sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB, Keys.TAB,"Computer",Keys.ENTER).perform();


	}

	
}
