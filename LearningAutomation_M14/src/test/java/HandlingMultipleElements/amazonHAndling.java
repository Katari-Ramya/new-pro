package HandlingMultipleElements;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazonHAndling {

	
		private static final String Selinium = null;

		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Search Data: ");
			String data = sc.nextLine();
			System.out.println("Enter the Suggestion to click: ");
			int n = sc.nextInt();
			
//			String data = "selinium";
			
			//1.Open the Browser
			
			ChromeDriver driver = new ChromeDriver();
			
			//Add Implicitly wait Statement
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			
			//2.Navigate to the Application via Url
			
			driver.get("https://www.amazon.in/");
			
			//3. Verify the Page
			
			System.out.println("Title is : " + driver.getTitle());
			
			//4.Identify the Search Box and Store it
			
			WebElement searchBox = driver.findElement(By.id("field-keywords"));
			
			
			//5.Validate the Search Box --> Is Displayed and Is Enabled
			
			System.out.println("DisplayStatus:" + searchBox.isDisplayed());
			System.out.println("EabledStatus:" + searchBox.isEnabled());
			
			//6.Perform an Action --> Enter Search Box Data in the Search Box
			
			searchBox.sendKeys(data);
			
			//7.Fetch/Identify all the Suggestions and Store it
			
			List<WebElement> allSuggestions = driver.findElements(By.xpath("//span[text()=' for woman western']'" + data+"')]")); 
			
			//8.Fetch the Count of List
			
			int count = allSuggestions.size();
			System.out.println("Count of the Suggestions : " + count);
			
			//9.Verify All Suggestions --> Text
			
			
			for (int i = 0; i < count; i++) {
				
				String text = allSuggestions.get(i).getText();
				System.out.println(text);
				
			}
			
			//10.click on the nth Search

			
			for (int i = 0; i < count; i++) {
//				int n = 3;
				if(i == n)
				{
					Thread.sleep(4000);
					allSuggestions.get(i).click();
				}
				
			}
			
			
			
			
			
			
			//11.close the Browser
			
			driver.close();
			
			
			

	}

}
