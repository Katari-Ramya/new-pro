package LearnWebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnGetTitle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1.Open the Browser - Chrome
		WebDriver driver = new ChromeDriver();
		
		//2.Navigate to the Application via url
		driver.get("https://www.saucedemo.com/");
		
		//3.Verify the page using Title
		String expectedtitle = "Swag Labs";
		String actualtitle =driver.getTitle();
		if (expectedtitle.equals(actualtitle)) {
			System.out.println("Title Verified : Test Pass");
			System.out.println("Title is :"+ actualtitle);
			
		} else {
			System.out.println("Title Verified : Test Fail");

		}

	}

}
