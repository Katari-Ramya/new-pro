package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnPartialLinkText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.Open the Browser

				WebDriver driver = new ChromeDriver();

				// Maximize the Browser

				driver.manage().window().maximize();

				// 2.Navigate the Application via Url

				driver.get("https://demowebshop.tricentis.com/");

				// Verify the Page

				System.out.println("Title is:" + driver.getTitle());

				// 3.Identify the Register in the Hyper link by using - Link Text
//				Locator and store it

				WebElement element = driver.findElement(By.partialLinkText("Regi"));

				// 4.Verifying the Hyper link Is Enabled And Is Displayed or not

				if (element.isDisplayed() && element.isEnabled()) {

					System.out.println("element Is Verified : It is Displayed ");
					System.out.println("element Is Verified : It is Enabled ");

				} else {

					System.out.println("element Is Verified : It is Not Displayed ");
					System.out.println("element Is Verified : It is Not Enabled ");

				}

				// 5.Close the Browser

				driver.close();

			}

		}




