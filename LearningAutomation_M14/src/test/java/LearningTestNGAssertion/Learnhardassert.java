package LearningTestNGAssertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Learnhardassert {

	WebDriver driver;

	
	@Test
	public void m1() {

		driver = new ChromeDriver();

		driver.get("https://demowebshop.tricentis.com/");

		WebElement element = driver.findElement(By.xpath("//strong[text()='Newsletter']"));
		
		element.getText();

		String expectedCondition1 = "NEWSLETTER";
		
		String actualCondition1 = "NEWSLETTER";

		String actualCondition = element.getText();

		Assert.assertEquals(actualCondition1, expectedCondition1);
		
		System.out.println("Line 10");
		
	    Reporter.log("NewsLetter is Displayed", true);

	}

}
