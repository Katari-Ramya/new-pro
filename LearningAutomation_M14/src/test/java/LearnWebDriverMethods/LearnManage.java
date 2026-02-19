package LearnWebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnManage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browse- Chrome

		WebDriver driver = new ChromeDriver();

		// 2.Navigate to the Application via Url

		driver.get("https://shoppersstack.com/");

		// 3.Maximize the Browser

		
		  driver.manage().window().maximize();
		 

		// 4.Minimize the Browser

		 driver.manage().window().minimize(); 

		// 5.FullScreen Mode

		 driver.manage().window().fullscreen();

		// 6.Fetch the Size

		
		  driver.manage().window().getSize();
		 
		// 7.Fetch the Position

		
		  driver.manage().window().getPosition();
		 

		// 8.Set the Size

		
		   driver.manage().window().setSize(new Dimension(320, 100));
		 
		// 9.Set the Position

		 driver.manage().window().setPosition(new Point(10, 50));

	}

}
