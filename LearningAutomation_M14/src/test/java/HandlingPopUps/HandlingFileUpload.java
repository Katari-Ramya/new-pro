package HandlingPopUps;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUpload {

	public static void main(String[] args) {
		
		//1.Open the Browser
		WebDriver driver = new ChromeDriver();
		
		//2.Navigate to th-e Application via Url
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//3.Identify the Element By using Locator 
		WebElement Upload_button = driver.findElement(By.cssSelector("#file-upload"));
		
		File FileObj = new File("./data/My_SeleniumNotes");
		
		//Fetch The Absolute Path
		String File_Path = FileObj.getAbsolutePath();
		
		//Pass the File Path via Sendkeys
		Upload_button.sendKeys(File_Path);
		
		//WebElement Upload_area = driver.findElement(By.xpath(""));
		
		//Upload_area.sendKeys(File_Path);
		
		
		

	}

}
