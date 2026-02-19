package HandlingMouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingHiddenElements_SS {

	public static void main(String[] args) throws InterruptedException {

		// Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Waiting Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// Navigate the application via URL
		driver.get("https://shoppersstack.com/");

		// 1. Identify the element (Beauty) & Store it if necessary
		WebElement beauty_element = driver.findElement(By.id("beautyProducts"));

		// 2. Create an object for Actions class and pass the Driver control
		Actions obj = new Actions(driver);

		// 3. Call the Non-Static Method
		// 4. Call the mandatory Method ---> Perform
		obj.moveToElement(beauty_element).perform();

		Thread.sleep(2000);

		// Identify the (Kajal) element inside the mouse hover options & Perform the
		// action
		WebElement inside_beauty = driver.findElement(By.xpath("//a[text()='Beauty']/following::a[text()='Kajal'][1]"));
		obj.moveToElement(inside_beauty).click().perform();

		// Mouse hover on the Add To Cart button and Right click on it.
		WebElement cart_btn = driver.findElement(By.xpath("(//button[@type='button'])[1]"));
		obj.moveToElement(cart_btn).contextClick().perform();

		Thread.sleep(2000);

		
		// Close the Browser
		driver.close();

	}

}
