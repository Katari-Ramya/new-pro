package HandlingMouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleHiddenElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Implicitly Wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 2.Navigate to the Application via Url
		driver.get("https://demowebshop.tricentis.com/");
		
		//3.Mouse Actions
		
		//Identify the Element if Necessary
		//WebElement element = driver.findElement(By.xpath("//div[@class='header-menu']/ul[@class='top-menu']/li[2]/a"));
		//WebElement element = driver.findElement(By.xpath("//ul[@class='top-menu']/li[2]"));
		
		WebElement element = driver.findElement(By.xpath("//ul[@class='top-menu']/li[2]/a"));
		
		//Create an Object for Actions class and Pass Driver Control
		Actions obj = new Actions(driver);
		
		//Call the Non-Static methods
		
		//Call the Mandatory Methods -- Perform
		
		//Single Actions
		
		//obj.moveToElement(element).perform();
		
		//obj.doubleClick(element).perform();
		
		//obj.contextClick(element).perform();
		
		//Multiple Combination of Actions
		
		//obj.moveToElement(element).click().perform();
		
		//obj.moveToElement(element).doubleClick().perform();
		
		obj.moveToElement(element).contextClick().perform();
		
		

	}

}
