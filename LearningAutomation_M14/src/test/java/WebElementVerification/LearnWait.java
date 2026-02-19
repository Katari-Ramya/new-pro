package WebElementVerification;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearnWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser

				WebDriver driver = new ChromeDriver();

				// 2.Navigate the Application via Url

				driver.get("https://shoppersstack.com/");
				
				//3.Wait Statement Explicitly wait
				
				
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
				
				wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#loginBtn")));
				
				
				//4.Identify the Element and Store it
				
				WebElement element = driver.findElement(By.cssSelector("#loginBtn"));
				
				
				//5.Perform Action
				
				element.click();
				
				//6.Close the Browser
				
				driver.close();
				

	}

}
