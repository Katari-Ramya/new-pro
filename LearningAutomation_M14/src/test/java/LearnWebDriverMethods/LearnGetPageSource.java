package LearnWebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnGetPageSource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//1.Open the Browser - Chrome
		
		WebDriver driver = new ChromeDriver();
		
		
		
		//2.
		
		
		
		driver.get("https://www.flipkart.com/");
		
		//3.Fetch the Actual Source Code ---- Html Code 
		
		 String sourcecode=driver.getPageSource();
		 
		 
		 //4.Print on Console
		 System.out.println(sourcecode);
	

	}

}
