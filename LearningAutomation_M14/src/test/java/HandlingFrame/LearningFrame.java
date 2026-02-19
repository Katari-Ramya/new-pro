package HandlingFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningFrame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser

		WebDriver driver = new ChromeDriver();

		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate to the Application via Url

		driver.get("https://the-internet.herokuapp.com/nested_frames");

		// Switch the Driver Control From Main Page to Frame --> Using Index
		// driver.switchTo().frame(1);

		// Switch the Driver Control From Main Page to Frame --> Using String Name
		// driver.switchTo().frame("frame-bottom");

		// Switch the Driver Control From Main Page to Frame --> Using WebElement
		WebElement frame = driver.findElement(By.xpath("//frame[@name=\"frame-bottom\"]"));

		driver.switchTo().frame(frame);

		WebElement element = driver.findElement(By.xpath("//body[contains(text(),'BOTT')]"));
		System.out.println(element.isDisplayed());

	}

}
