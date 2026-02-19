package HandlingPropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static final String propertypath = "./src/test/resources/Commondata.Properties";

	public static void main(String[] args) throws IOException {

		String url = readData("url");
		String username = readData("username");
		String password = readData("password");

		// Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Waiting Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// Navigate to the application via URL
		driver.get(url);

		// Identify the Elements
		WebElement username_textfield = driver.findElement(By.id("user-name"));
		WebElement password_textfield = driver.findElement(By.id("password"));
		WebElement login_button = driver.findElement(By.id("login-button"));

		// Perform Action
		username_textfield.sendKeys(username);
		password_textfield.sendKeys(password);
		login_button.click();

	}

	public static String readData(String key) throws IOException {

		// 1. Convert the External File into Jva Understandable
		FileInputStream fis = new FileInputStream(propertypath);

		// 2. Create an object for Properties class
		Properties propertyobj = new Properties();

		// 3. Load all the Properties
		propertyobj.load(fis);

		// 4. Read / Fetch the data
		String data = propertyobj.getProperty(key);

		return data;

	}

}
