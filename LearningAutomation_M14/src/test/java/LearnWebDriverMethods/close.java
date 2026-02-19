package LearnWebDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class close {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1.Open the Browser - Chrome
		WebDriver driver = new ChromeDriver();
		
		//2.Navigate the Application via Url
		driver.get("https://shoppersstack.com/");
		
		//3.Click On the Icon
		driver.findElement(By.id("compare")).click();
		
		//4.Close the Browser
		driver.close();
		
		//5.Quit the Browser
		driver.quit();

	}

}
