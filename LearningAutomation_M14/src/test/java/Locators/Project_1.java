package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Project_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1.OPen the Browser - Chrome

		ChromeDriver driver = new ChromeDriver();

		// 1.5 Maximize the Browser

		driver.manage().window().maximize();

		// 2.Navigate to the Application via Url

		driver.get("https://www.saucedemo.com/");

		// 3.Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 4.Perform Login

		// 4.1 Identify the Element using xpath Locator and Store it

		WebElement UserName_Textfeild = driver.findElement(By.xpath("//input[@id='user-name']"));
		WebElement Password_Textfeild = driver.findElement(By.xpath("//input[@type='password']"));
		WebElement Login_Button = driver.findElement(By.xpath("//input[@value='Login']"));

		// 4.2 Validate the Element Is Displayed and Is Enabled

		if (UserName_Textfeild.isDisplayed() && UserName_Textfeild.isEnabled() && Password_Textfeild.isDisplayed()
				&& Password_Textfeild.isEnabled() && Login_Button.isDisplayed() && Login_Button.isEnabled()) {
			System.out.println("Element is Verified : It is Displayed");
			System.out.println("Element is Verified : It is Enabled");

		} else {
			System.out.println("Element is Verified : It is Not Displayed");
			System.out.println("Element is Verified : It is Not Enabled");

		}

		// 4.3.1 Perform Action 1

		UserName_Textfeild.sendKeys("standard_user");

		// 4.3.2 Perform Action 2

		Password_Textfeild.sendKeys("secret_sauce");

		// 4.3.1 Perform Action 3

		Login_Button.click();

		// 5.Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 6.Click on the nth Product (1st Product)

		// Wait for and get the first product description
		//WebElement Product1 = driver.findElement(By.xpath("(//div[@class='inventory_item_description'])[1]"));
		String productName = driver.findElement(By.xpath(".//div[contains(@class,'inventory_item_name')]")).getText();
		String productDesc = driver.findElement(By.xpath(".//div[contains(@class,'inventory_item_desc')]")).getText();

		// Wait for and get the first product price
		String Product1_Price = driver.findElement(By.xpath("(//div[@class='inventory_item_price'])[1]")).getText();
		// String price = Product1_Price.getText();

		// Print the actual text content
		System.out.println("Product Name: " + productName);
		System.out.println("Product Description: " + productDesc);
		// System.out.println("Product Price: " + price);
		System.out.println("Product Price: " + Product1_Price);
		

		// 7. Verify the Page

		System.out.println("Title is:" + driver.getTitle());

		// 8.Verify the Product Which is Clicked

		
		String product_Name = driver.findElement(By.xpath(".//div[contains(@class,'inventory_item_name')]"))
				.getText();
		String product_Desc = driver.findElement(By.xpath(".//div[contains(@class,'inventory_item_desc')]"))
				.getText();

		// Wait for and get the first product price
		String Product_1_Price = driver.findElement(By.xpath("(//div[@class='inventory_item_price'])[1]")).getText();
		// String price = Product1_Price.getText();

		// Print the actual text content
		System.out.println("Product Name: " + product_Name);
		System.out.println("Product Description: " + product_Desc);
		// System.out.println("Product Price: " + price);
		System.out.println("Product Price: " + Product_1_Price);

		// 9.Click on Add to Cart Button

		driver.findElement(By.className("Add to cart")).click();

		// 10. Verify the product is Added to the Shopping Cart or not

		System.out.println("Product is Added to the Cart");

		// 11.Click on Cart icon

		driver.findElement(By.className("shopping_cart_link")).click();

		// 12. Verify the Product Available on the Cart and Confirm.

		System.out.println("Product is Display on the Cart");

		// 13.Click on Checkout Button
		driver.findElement(By.className("Checkout")).click();

		// 14.Verify the Page

		System.out.println("checkout your information page");

		// 15.Provide Checkout Information

		WebElement firstname_Textfield = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		WebElement secondname_Textfield = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		WebElement postalcode_Textfield = driver.findElement(By.xpath("//input[@placeholder='Zip/Postal Code']"));

		// 15.1validate the element is displayed and enabled
		if (firstname_Textfield.isDisplayed() && firstname_Textfield.isEnabled() && secondname_Textfield.isDisplayed()
				&& secondname_Textfield.isEnabled() && postalcode_Textfield.isDisplayed()
				&& postalcode_Textfield.isEnabled()) {
			System.out.println("element is verified : It is Displayed");
			System.out.println("element is verified : It is Enabled");
		}

		// 15.2 Perform the action
		firstname_Textfield.sendKeys("Ramya");

		// (15.3)Perform login action2
		secondname_Textfield.sendKeys("Katari");

		// (15.4)Perform login action3
		postalcode_Textfield.sendKeys("522002");

		// 16.Click on Continue Button on the Checkout Page

		driver.findElement(By.className("Continue")).click();

		// 17.Verify the Product Informations

		driver.findElement(By.className("Payment Information:")).getText();

		// 18.Click on Finish Button

		driver.findElement(By.className("Finish")).click();

		// 19.Verify the Confirmation Message
		System.out.println("Thank you for your order message should display");

		// 20.Click on Menu Bar
		driver.findElement(By.id("react-burger-menu-btn")).click();

		// 21.Click on Logout

		driver.findElement(By.id("logout")).click();

		// 22.Verify the Page
		System.out.println("Login page should display");

		// 23.Close the Browser

         driver.close();

	}

}
