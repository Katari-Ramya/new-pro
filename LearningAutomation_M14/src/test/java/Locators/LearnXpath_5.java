package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/** Verify the User is Able to login using --> Locator Xpath using Group Indexing*/

public class LearnXpath_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser - Chrome

		WebDriver driver = new ChromeDriver();

		// Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate the Application via Url

		driver.get("https://www.saucedemo.com/");

		// Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 3.Identify the Element using - xpath Locator using Group Indexing and Store
		// it

		//WebElement Usernmae_Textfeild = driver.findElement(By.xpath("(//input)[1]"));
		//WebElement Password_TextFeild = driver.findElement(By.xpath("(//input)[2]"));
		//WebElement Login_Button = driver.findElement(By.xpath("(//input)[3]"));
		
		// Using attribute-based XPath directly (best for stability):
		WebElement Usernmae_Textfeild = driver.findElement(By.xpath("//input[@data-test='username']"));
		WebElement Password_TextFeild = driver.findElement(By.xpath("//input[@data-test='password']"));
		WebElement Login_Button = driver.findElement(By.xpath("//input[@data-test='login-button']"));
		
		// Using indexing:
		//WebElement Usernmae_Textfeild = driver.findElement(By.xpath("(//input)[1]"));
		//WebElement Password_TextFeild = driver.findElement(By.xpath("(//input)[2]"));
		//WebElement Login_Button = driver.findElement(By.xpath("(//input)[3]"));



		// 4.Validate the Element Is Displayed and Is Enabled

		if (Usernmae_Textfeild.isDisplayed() && Usernmae_Textfeild.isEnabled() && Password_TextFeild.isDisplayed()
				&& Password_TextFeild.isEnabled() && Login_Button.isDisplayed() && Login_Button.isEnabled()) {
			System.out.println("element Is Verified : It is Displayed ");
			System.out.println("element Is Verified : It is Enabled ");

		} else {
			System.out.println("element Is Verified : It is Not Displayed ");
			System.out.println("element Is Verified : It is Not Enabled ");

		}

		// 5.Perform Login Action 1

		Usernmae_Textfeild.sendKeys("standard_user");

		// Perform Login Action 2
		
		Password_TextFeild.sendKeys("secret_sauce");

		// Perform Login Action 3
		
		Login_Button.click();

		// 6.Close the Browser

		driver.close();

	}

}
