package HandlingMultipleElements;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHyperLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1.Open the Browser

		ChromeDriver driver = new ChromeDriver();

		// 2.Navigate to the Application via Url

		driver.get("https://www.netflix.com/");

		// 3. Verify the Page

		System.out.println("Title is : " + driver.getTitle());

		// 4.Fetch/Identify all the Suggestions and Store it

		List<WebElement> allHyperLinks = driver.findElements(By.xpath("//a"));

		// 5.Fetch the Count of List

		int count = allHyperLinks.size();
		System.out.println("Count of the Suggestions : " + count);

		// 6.Verify All Suggestions --> Text

		for (int i = 0; i < count; i++) {

			String text = allHyperLinks.get(i).getText();
			System.out.println(text);

		}

		// 7.close the Browser

		driver.close();
		System.out.println("Execution Completed.....!!!!!");

	}
}
