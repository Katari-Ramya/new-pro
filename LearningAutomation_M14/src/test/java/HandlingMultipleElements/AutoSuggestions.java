package HandlingMultipleElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {
	public static void main(String[] args) {
		String data = "Selenium";
		//Open the Browser
		WebDriver driver = new ChromeDriver();
		//Wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//Navigate to the Application via Url
		driver.get("https://www.google.com/");
		//Verify the Page
		System.out.println("Title is:" + driver.getTitle());
		//Identify the WebElement -- SearchBox
		WebElement element = driver.findElement(By.xpath("//textarea[@name='q']"));
		//Validate SearchBox -- Is Displayed & Is Enabled
		System.out.println("SearchBox:" + element.isDisplayed());
		System.out.println("SearchBox:" + element.isEnabled());
		//Perform Action
		element.sendKeys(data);
		//Fetch the all Suggestions
		WebElement allSuggestions = driver.findElement(By.xpath("//span[text()='selenium']"));
		//fetch the Count of the List
		//int count = ((Object) allSuggestions).Size();
		//System.out.println("Count of All Suggestions" + );

	}

}
