package WebElementVerification;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser

		WebDriver driver = new ChromeDriver();

		// 2.Navigate the Application via Url

		driver.get("https://demowebshop.tricentis.com/");
		
		//3. Verify the Page
		System.out.println("Title is : "+ driver.getTitle());
		

		// 4.Identify the Element and Store it

		WebElement element = driver.findElement(By.cssSelector("#pollanswers-1"));
		
		//5.Validate the Element --> is Selected or Not
		
		if (element.isSelected()) {
			System.out.println("Element is Already Selected");
			
			
			
		} else {
			System.out.println("Element is  Not Already Selected");
			

		}
		 
		element.click();
		
		if (element.isSelected()) {
			System.out.println("Element is Already Selected");
			
			
		} else {
			System.out.println("Element is  Not Already Selected");
			

		}
		
		//6.Close the Browser
		
		driver.close();
		
		


	}

}
