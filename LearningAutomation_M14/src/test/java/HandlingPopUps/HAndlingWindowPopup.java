package HandlingPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HAndlingWindowPopup {

	public static void main(String[] args) {
		// 1.Open the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Browser
		driver.manage().window().maximize();

		// Implicitly Wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 2.Navigate to the Application via Url
		driver.get("https://in.indeed.com/");

		WebElement Sign_in = driver.findElement(By.partialLinkText("Sign"));

		Sign_in.click();

		WebElement continue_with_Apple = driver.findElement(By.xpath("//span[text()='Continue with Apple']"));

		continue_with_Apple.click();

		// Verify the Id --> Parent Id and Child Id

		String parent_id = driver.getWindowHandle();
		System.out.println(parent_id);

		Set<String> allwindow_id = driver.getWindowHandles();
		System.out.println(allwindow_id);

		for (String window_id : allwindow_id) {

			// Switch the Control From Main Page to Window
			driver.switchTo().window(window_id);

			if (parent_id.equals(window_id)) {
				System.out.println("Parent Id");

			} else {
				System.out.println("Child Id");

				// Perform Action Inside the Window

				WebElement textfield = driver.findElement(By.cssSelector("#account_name_text_field"));
				textfield.sendKeys("25368954789653255682");

			}

		}

		driver.quit();

	}

}
