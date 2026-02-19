package Locators;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LearnScannerXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		
		//user choice
				Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter the product number");
				int index=sc.nextInt();
				
				//1.open the Browser
				WebDriver driver=new ChromeDriver();
				
				//maximize the Browser
				driver.manage().window().maximize();
				
				//2.Navigate to the application to the application via URL
				driver.get("https://www.saucedemo.com/");
				
				//3.verify the page
				System.out.println("Title is:"+ driver.getTitle());

				//4.Identify the element using-->xpath2 Locator and store it
				WebElement UserName_Textfield =driver.findElement(By.xpath("//input[contains(@placeholder,'User')]"));
				WebElement Password_Textfield =driver.findElement(By.xpath("//input[contains(@type,'pass')]"));
				WebElement Login_Button =driver.findElement(By.xpath("//input[contains(@value,'Log')]"));
				
				//Perform the action
				UserName_Textfield.sendKeys("standard_user");
				
				//6.perform login action2
				Password_Textfield.sendKeys("secret_sauce");
				
				//perform login action3
				Login_Button.click();
				
				//7.Identify the product name and price
				WebElement prd =driver.findElement(By.xpath("(//div[@class='inventory_item_name '])[2]"));
				
				if(index==1)
				{
					
					//fetch the text value of the prd name
					String firstprd_name =prd.getText();
					
					//print on console
					System.out.println(" first prd name is :"+firstprd_name);
				}
				else
				{
					System.out.println("u have entered invalid prd");
				}
				
				//close the browser
				driver.quit();
				sc.close();
				}
				
			}

	
