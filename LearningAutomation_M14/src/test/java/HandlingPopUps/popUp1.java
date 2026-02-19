package HandlingPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class popUp1 {

	public static void main(String[] args) throws InterruptedException {

		// open the broswer
		WebDriver driver = new ChromeDriver();
		// maximize the broswer
		driver.manage().window().maximize();
		// implicitly wait method
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		// navigation to the application via url
		driver.get("https://shoppersstack.com/products_page/20");

		//WebElement women_button = driver.findElement(By.xpath("//a[@id='women']"));
		//women_button.click();
		//driver.navigate().refresh();

		Thread.sleep(5000);
//WebElement product_button = driver.findElement(By.xpath("//span[text()='Women Printed Viscose Rayon Straigh...']"));
		//product_button.click();

		WebElement compare = driver.findElement(By.cssSelector("#compare"));
		compare.click();

		// verify the id-parent id and child
		String parent_id = driver.getWindowHandle();
		System.out.println(parent_id);

		Set<String> allwindow_id = driver.getWindowHandles();
		System.out.println(allwindow_id);
		//int size = allwindow_id.size();

		for (String window_id : allwindow_id) {

		// switch the control from main page to window
		driver.switchTo().window(window_id);

		if (parent_id.equals(window_id)) {
		System.out.println("parent Id");
		driver.close();
		}

		else if (!parent_id.equals(window_id))  {
		System.out.println("Child Id");
		driver.close();

			}
			//size--;
		}
	}
}