package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/** Verify the 1St Product Name*/

public class LearnXpath_3 {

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

		// 3.Identify the Element using - xpath Locator and Store it

		WebElement Usernmae_Textfeild = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		WebElement Password_TextFeild = driver.findElement(By.xpath("//input[@name='password']"));
		WebElement Login_Button= driver.findElement(By.xpath("//input[@value='Login']"));

		// 4.Validate the Element Is Displayed and Is Enabled

		if (Usernmae_Textfeild.isDisplayed() &&Usernmae_Textfeild.isEnabled() && Password_TextFeild.isDisplayed() && Password_TextFeild.isEnabled()
				&& Login_Button.isDisplayed() && Login_Button.isEnabled()) {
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
		
		//Perform Login Action 3
		Login_Button.click();
		
		//Identify the 1st Product Name
		
		WebElement firstprd = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
		
		//Fetch the Text Value  of 1st Product Name
		
		String firstprd_name = firstprd.getText();
		
		//Print the Console
		
		System.out.println("First Product Name is :" + firstprd_name);
		
		
		//Identify the 1st Product Name
		
				WebElement firstprd1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']"));
				WebElement productPrice = driver.findElement(By.xpath("//div[@class='inventory_item_price']"));

				//Fetch the Text Value  of 1st Product Name
				
				String firstprd_name1 = firstprd.getText();
				
				//Fetch the Price of the 1st Product
				
				String firstprd_price = productPrice.getText();
				
				//Print the Console
				
				System.out.println("First Product Name is :" + firstprd_name1);
				
				System.out.println("First Product price is :" + firstprd_price);
				
				
				
				
				//Identify the 2nd Product Name
				
				WebElement firstprd2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']"));
				
				//Fetch the Text Value  of 2nd Product Name
				
				String firstprd_name2 = firstprd.getText();
				
				//Print the Console
				
				System.out.println("First Product Name is :" + firstprd_name2);
				
				
				
				//Identify the 3rd Product Name
				
				WebElement firstprd3 = driver.findElement(By.xpath("//div[text()='Sauce Labs Fleece Jacket']"));
				
				//Fetch the Text Value  of 3rd Product Name
				
				String firstprd_name3 = firstprd3.getText();
				
				//Print the Console
				
				System.out.println("First Product Name is :" + firstprd_name3);
				
				
				
				//Identify the 4th Product Name
				
				WebElement firstprd4 = driver.findElement(By.xpath("//div[text()='Sauce Labs Onesie']"));
				
				//Fetch the Text Value  of 1st Product Name
				
				String firstprd_name4 = firstprd.getText();
				
				//Print the Console
				
				System.out.println("First Product Name is :" + firstprd_name4);
				
				
				//Identify the 5th Product Name
				
				WebElement firstprd5 = driver.findElement(By.xpath("//div[text()='Test.allTheThings() T-Shirt (Red)']"));
				
				//Fetch the Text Value  of 1st Product Name Test.allTheThings() T-Shirt (Red)
				
				String firstprd_name5 = firstprd.getText();
				
				//Print the Console
				
				System.out.println("First Product Name is :" + firstprd_name5);
				
		
		
		
		
		
		
		

		// 6.Close the Browser

		
		
		driver.close();


	}

}
