package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicitly_Wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	  ChromeDriver driver = new ChromeDriver();
	  
	  driver.get("https://www.saucedemo.com/");
	  
	// Implicit wait: 10 sec
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	  // Example 1: Works
	  WebElement Usernmae_Textfeild = driver.findElement(By.id("user-name"));
	 
	  // If element is not in DOM immediately, Selenium will wait up to 10 seconds for it to appear in DOM.
	  WebElement Password_TextFeild = driver.findElement(By.id("password"));
	  
	  // Example 2: Does NOT help
	  WebElement Login_Button = driver.findElement(By.id("login-button"));
	  

		if (Usernmae_Textfeild.isDisplayed() &&Usernmae_Textfeild.isEnabled() && Password_TextFeild.isDisplayed() && Password_TextFeild.isEnabled()
				&& Login_Button.isDisplayed() && Login_Button.isEnabled()) {
			System.out.println("element Is Verified : It is Displayed ");
			System.out.println("element Is Verified : It is Enabled ");

		} else {
			System.out.println("element Is Verified : It is Not Displayed ");
			System.out.println("element Is Verified : It is Not Enabled ");

		}
		Usernmae_Textfeild.sendKeys("standard_user");
		Password_TextFeild.sendKeys("secret_sauce");
	  Login_Button.click();
	  // If the button is in DOM but not clickable (maybe covered by a loader), implicit wait doesn't care — it thinks "I found it!"
	  // It will try to click and may fail with ElementNotInteractableException or ElementClickInterceptedException.
      

	}

}
