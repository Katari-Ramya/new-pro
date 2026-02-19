package HandlingPopUps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LeraningNotificationPopUps {

	public static void main(String[] args) {

		// Create an Object for Browser Setting Class

		ChromeOptions option = new ChromeOptions();

		// Customize Browser Setting - Disable Notification

		option.addArguments("--disable-Notification");

		// Open the Browser with Custome Settings

		WebDriver driver = new ChromeDriver(option);

		// Navigate to the application via Url

		driver.get("https://www.easemytrip.com/");

	}

}
