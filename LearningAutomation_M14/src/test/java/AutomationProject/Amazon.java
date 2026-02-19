package AutomationProject;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

class Amazon {

	public static void main(String[] args) throws InterruptedException, IOException {

		// 1. Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Set implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 2. Navigate to Amazon
		driver.get("https://www.amazon.in/");

		// 3. Identify the Search Box
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox")); // Corrected ID

		// 4. Validate the Search Box
		System.out.println("Display Status: " + searchBox.isDisplayed());
		System.out.println("Enabled Status: " + searchBox.isEnabled());

		// 5. Send search keyword
		String data = "dress"; // Sample input
		searchBox.sendKeys(data);

		// 6. Wait for suggestions to appear (Thread.sleep used here for simplicity)
		Thread.sleep(2000);

		// 7. Fetch suggestions
		List<WebElement> allSuggestions = driver
				.findElements(By.xpath("//div[@class='s-suggestion-container']//div[contains(text(),'" + data + "')]"));

		// 8. Count suggestions
		int count = allSuggestions.size();
		System.out.println("Count of Suggestions: " + count);
		/*
		 * // 9. Print all suggestions for (int i = 0; i < count; i++) { String text =
		 * allSuggestions.get(i).getText(); System.out.println((i + 1) + ". " + text); }
		 * 
		 * // 10. Click on nth suggestion (Example: 2nd suggestion - index 1) int n = 1;
		 * if (n < count) { allSuggestions.get(n).click(); }
		 */

		// 11. Wait for navigation
		Thread.sleep(3000);

		// 12. Capture screenshot of search result page
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
		String currentDate = sdf.format(new Date());
		File dest = new File("./Screenshot/AmazonSuggestions" + currentDate + ".png");

		// Create Screenshot folder if not exists
		dest.getParentFile().mkdirs();

		FileHandler.copy(src, dest);

		// 13. Close the browser
		driver.quit();

		System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
	}
}
