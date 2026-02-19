package LearnWebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnGetCurrentUrl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//1.Open the Browser - Chrome
	
		WebDriver driver = new ChromeDriver();
		
		//2.Navigate to the Application via url
		
		driver.get("https://www.saucedemo.com/");
		
		//3.Verify the page using Current Url
	
		String ExpectedCurrentUrl ="https://www.saucedemo.com/";
		String ActualCurrentUrl = driver.getCurrentUrl();
		if (ExpectedCurrentUrl.equals(ActualCurrentUrl)) {
			System.out.println("Current Url is Verified : Test Pass");
			System.out.println("Current Url is:" + ActualCurrentUrl);
			
		} else {
			System.out.println("Current Url is Verified : Test Fail");
			
			
			

		}

	}

}
