package LearnWebDriverMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.net.UrlChecker;

public class LearnNavigate {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		
		//1.Open the Browser - Chrome
		
		WebDriver driver = new ChromeDriver();
		
		//2.Navigate the Application via Url
		
		
		driver.get("https://www.netflix.com/in/");
		
		//3.Navigate the Application via Url - Using to(String url)
		
		driver.navigate().to("https://www.netflix.com/in/");
		
		//4..Navigate to the Application via Url - Using to(URL url)
		URL url_app=new URL("https://www.flipkart.com/");
		
		//driver.navigate().to(new URL("https://www.amazon.in/"));
		driver.navigate().to(url_app);
		
		//5.Perform the Backward Navigation to 2nd Page
		
		driver.navigate().back();
		
		//6.Perform The Forward Navigation to 3rd Page
		
		driver.navigate().forward();
		
		//7.Reload the Same Page
		
		driver.navigate().refresh();
	

	}

}
