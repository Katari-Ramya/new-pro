package AutomationProject;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.JavascriptExecutor;

public class Exam {

	public static void main(String[] args) throws IOException, InterruptedException {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the search data:");
		String data = sc.nextLine();
		System.out.println("Enter the suggestion number to be clicked (starting from 1):");
		int n = sc.nextInt() - 1; // Convert to 0-based index

		// Open the browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
		String currentDate = sdf.format(new Date());

		// Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// Navigate to Amazon
		driver.get("https://www.amazon.in/");
		System.out.println("Page Title: " + driver.getTitle());

		// Find and validate the search box
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		System.out.println("Search box displayed: " + searchBox.isDisplayed());
		System.out.println("Search box enabled: " + searchBox.isEnabled());

		// Enter data in search box
		searchBox.sendKeys(data);

		// Wait for suggestions to load
		Thread.sleep(2000);

		// Fetch suggestions
		List<WebElement> allSuggestions = driver.findElements(By.xpath("//div[@class='s-suggestion-container']/div"));

		int count = allSuggestions.size();
		System.out.println("Number of suggestions: " + count);

		// Print all suggestions
		for (int i = 0; i < count; i++) {
			System.out.println(i  + " " + allSuggestions.get(i).getText());
		}

		// Capture screenshot of suggestions only
		if (count > 0) {
			WebElement suggestionBlock = driver
					.findElement(By.xpath("//div[@class='s-suggestion-container']/ancestor::div[1]/parent::div"));
			File temp = suggestionBlock.getScreenshotAs(OutputType.FILE);
			File dest = new File("./Screenshot/Suggestions_" + currentDate + ".png");
			dest.getParentFile().mkdirs(); // Ensure folder exists
			FileHandler.copy(temp, dest);
			System.out.println("Suggestions screenshot saved at: " + dest.getAbsolutePath());
		} else {
			System.out.println("No suggestions found for the input.");
		}

		// Click on the nth suggestion (if valid)
		if (n >= 0 && n < count) {
			allSuggestions.get(n).click();
		} else {
			System.out.println("Invalid suggestion number entered.");
		}

		// Scroll to bottom (simulate loading more products)
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		// Optionally: capture full page screenshot
		File fullTemp = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File fullDest = new File("./Screenshot/FullPage_" + currentDate + ".png");
		FileHandler.copy(fullTemp, fullDest);
		System.out.println("Full page screenshot saved at: " + fullDest.getAbsolutePath());

		// Close resources
		driver.quit();
		sc.close();
	}
}
