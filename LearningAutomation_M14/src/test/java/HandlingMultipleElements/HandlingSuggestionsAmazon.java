package HandlingMultipleElements;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSuggestionsAmazon {

	public static void main(String[] args) throws InterruptedException {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Search data");
		String data = sc.next();

		System.out.println("Enter the search suggestion number");
		int n = sc.nextInt();

		// 1. Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Waiting Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 2. Navigate to the application via URL
		driver.get("https://www.amazon.in/");

		// 3. Verify the Page
		System.out.println("Title is : " + driver.getTitle());

		// 4. Identify the Search Box & Store it
		WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));

		// 5. Verify the Search --> is Displayed and Enabled
		System.out.println("Displayed Status : " + searchbox.isDisplayed());
		System.out.println("Enabled Status : " + searchbox.isEnabled());

		// 6. Perform Action --> Enter the search data in the Search box
		searchbox.sendKeys(data);

		// 7. Fetch / Identify all the suggestions & Store it
		List<WebElement> allsuggestions = driver.findElements(By.xpath("//div[contains(text(), '" + data + "')]"));

		// Fetch the count of List
		int count = allsuggestions.size();
		System.out.println(count);

		// 8. Verify all the suggestions Text

		for (int i = 0; i < count; i++) {

			String text = allsuggestions.get(i).getText();
			System.out.println(text);

		}

		// 9. Click on the Nth suggestion
		for (int i = 0; i < count; i++) {

			if (i == n) {
				Thread.sleep(4000);
				allsuggestions.get(i).click();
			}

		}

		// 10. Close the Browser
		driver.close();

	}

}
