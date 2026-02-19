package HandlingMouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleDragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Implicitly Wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 2.Navigate to the Application via Url
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");

		// Identify the Drag Element
		WebElement dragele4 = driver.findElement(By.id("box1"));
		WebElement dragele5 = driver.findElement(By.id("box2"));
		WebElement dragele6 = driver.findElement(By.id("box3"));
		WebElement dragele7 = driver.findElement(By.id("box4"));
		WebElement dragele1 = driver.findElement(By.id("box5"));
		WebElement dragele2 = driver.findElement(By.id("box6"));
		WebElement dragele3 = driver.findElement(By.id("box7"));

		// Identify the Drop Element
		WebElement dropele4 = driver.findElement(By.id("box101"));
		WebElement dropele5 = driver.findElement(By.id("box102"));
		WebElement dropele6 = driver.findElement(By.id("box103"));
		WebElement dropele7 = driver.findElement(By.id("box104"));
		WebElement dropele1 = driver.findElement(By.id("box105"));
		WebElement dropele2 = driver.findElement(By.id("box106"));
		WebElement dropele3 = driver.findElement(By.id("box107"));

		// Create an Object for an Actions class and pass the control driver
		Actions obj = new Actions(driver);
		obj.dragAndDrop(dragele1, dropele1).perform();
		obj.dragAndDrop(dragele2, dropele2).perform();
		obj.dragAndDrop(dragele3, dropele3).perform();
		obj.dragAndDrop(dragele4, dropele4).perform();
		obj.dragAndDrop(dragele5, dropele5).perform();
		obj.dragAndDrop(dragele6, dropele6).perform();
		obj.dragAndDrop(dragele7, dropele7).perform();

		// Call the Method by using "Click and Hold the Release

//		obj.clickAndHold(dragele1).release(dropele1).perform();
//		obj.clickAndHold(dragele2).release(dropele2).perform();
//      obj.clickAndHold(dragele3).release(dropele3).perform();
//      obj.clickAndHold(dragele4).release(dropele4).perform();
//      obj.clickAndHold(dragele5).release(dropele5).perform();
//      obj.clickAndHold(dragele6).release(dropele6).perform();
//      obj.clickAndHold(dragele7).release(dropele7).perform();

		// Call the method by using Compound Actions

//		obj.moveToElement(dragele1).clickAndHold().perform();
//		obj.moveToElement(dragele2).clickAndHold().perform();
//      obj.moveToElement(dragele3).clickAndHold().perform();
//      obj.moveToElement(dragele4).clickAndHold().perform();
//		obj.moveToElement(dragele5).clickAndHold().perform();
//		obj.moveToElement(dragele6).clickAndHold().perform();
//		obj.moveToElement(dragele7).clickAndHold().perform();

//		obj.moveToElement(dropele1).release().perform();
//		obj.moveToElement(dropele2).release().perform();
//		obj.moveToElement(dropele3).release().perform();
//		obj.moveToElement(dropele4).release().perform();
//		obj.moveToElement(dropele5).release().perform();
//		obj.moveToElement(dropele6).release().perform();
//		obj.moveToElement(dropele7).release().perform();

		obj.moveToElement(dragele1).clickAndHold().perform();
		obj.moveToElement(dropele1).release().perform();

		obj.moveToElement(dragele2).clickAndHold().perform();
		obj.moveToElement(dropele2).release().perform();

		obj.moveToElement(dragele3).clickAndHold().perform();
		obj.moveToElement(dropele3).release().perform();

		obj.moveToElement(dragele4).clickAndHold().perform();
		obj.moveToElement(dropele4).release().perform();

		obj.moveToElement(dragele5).clickAndHold().perform();
		obj.moveToElement(dropele5).release().perform();

		obj.moveToElement(dragele6).clickAndHold().perform();
		obj.moveToElement(dropele6).release().perform();

		obj.moveToElement(dragele7).clickAndHold().perform();
		obj.moveToElement(dropele7).release().perform();

		// close the browser
		driver.close();

	}
}
