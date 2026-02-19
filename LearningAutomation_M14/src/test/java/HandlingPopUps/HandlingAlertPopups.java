package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingAlertPopups {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser

		WebDriver driver = new ChromeDriver();

		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navgate to the Application via Url

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		// Identify the Element on the Webpage using Locator --> Xpath and store it

		WebElement alertpopup = driver.findElement(By.xpath("//button[contains(text(),'Prompt')]"));

		// Perform Action

		alertpopup.click();

		// System.out.println("Alert is Present");

		// Waiting Statement

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.alertIsPresent());

		System.out.println("Alert is Present");

		// 1.Fetch the Alert
		System.out.println(driver.switchTo().alert().getText());
		// 2.To pass the Data

		driver.switchTo().alert().sendKeys("Java");

		// 3.Click on Ok Button

		driver.switchTo().alert().accept();

	}

}
