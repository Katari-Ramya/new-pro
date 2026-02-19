package AutomationProject;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Exam1 {

	public static void main(String[] args) throws InterruptedException, IOException {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Search data:");
		String data = sc.nextLine();
		System.out.println("Suggestions(from 1 to n):");
		int userinput = sc.nextInt();

		// 1.open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the browser
		driver.manage().window().maximize();

		// Add Implicitly wait statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// 2.Navigate to the Application via url
		driver.get("https://www.amazon.in/");

		// 3.Identify the SearchBox and Store it
		WebElement searchbox = driver.findElement(By.id("twotabsearchtextbox"));

		System.out.println("Identify the Search Box");

		// validate the searchbox -- Is displayed and is Enabled
		if (searchbox.isDisplayed() && searchbox.isEnabled()) {
			System.out.println("It is Displayed");
			System.out.println("It is Enabled");

		} else {

			System.out.println("It is Not Displayed");
			System.out.println("It is Not Enabled");

		}

		// Perform Action --- Enter the data into the SearchBox
		searchbox.sendKeys(data);

		// fetch/Identify the all the Suggestions
		List<WebElement> allsuggestions = driver.findElements(By.xpath("//span[contains(text(),'\" + data + \"')]"));

		Thread.sleep(1000);

		// Count the all the Suggestions
		int count = allsuggestions.size();

		// verify the all The Suggestions
		for (int i = 0; i < count; i++) {

			String text = allsuggestions.get(i).getText();
			System.out.println(text);

		}
		// Capture the Screenshot

		// Perform the Typecasting from webdriver to Takesscreenshot

		TakesScreenshot ts = (TakesScreenshot) driver;

		// Call the Screenshot method and store in the temporary path
		File src = ts.getScreenshotAs(OutputType.FILE);

		SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd-hh-mm-ss");
		String currentdate = sdf.format(new Date());
		System.out.println(currentdate);

		// Create a Permanent path to store the Screenshot
		File dest = new File("./Screenshot/Exam'" + currentdate + "'.png");

		// Copy the temporary path into permanent path
		FileHandler.copy(src, dest);

		System.out.println("Screenshot taken done");

		// Click on the nth Product

		for (int i = 0; i < count; i++) {

			if (i == userinput) {
				allsuggestions.get(i).click();

			} else {

				System.out.println("Invalid suggestion number entered.");

			}

		}
		System.out.println("User take nth input");

		// Scrolling Actions

		// Perform typecasting from Webdriver to JavaScriptExecutor
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		WebElement element = driver.findElement(By.xpath("//div[@class='nav-logo-base nav-sprite']"));

		// call the execute script method
		jse.executeScript("arguments[0].scrollIntoView(true)", element);

		Thread.sleep(5000);
		jse.executeScript("arguments[0].scrollIntoView(false)", element);

		System.out.println("Javascript Execution done");
		
		sc.close();
		driver.quit();

	}

}
