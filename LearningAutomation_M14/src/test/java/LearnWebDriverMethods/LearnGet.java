package LearnWebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnGet {
	public static void main(String[] args) {
		//1.Open the Browser - Chrome
		WebDriver driver = new ChromeDriver();
		
		//2.Navigate to the Application via url
		driver.get("https://www.w3schools.com/");
	}

}
