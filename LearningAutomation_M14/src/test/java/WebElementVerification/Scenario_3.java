package WebElementVerification;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario_3 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.amazon.in/");

		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys("Bluetooth Headphones");

		WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));
		searchButton.click();

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		WebElement productImage = driver.findElement(By.cssSelector("img.s-image"));

		System.out.println("Display Status: " + productImage.isDisplayed());
		System.out.println("Enabled Status: " + productImage.isEnabled());

		String text = productImage.getText();
		System.out.println("Image Text: " + text);

		String text1 = productImage.getAttribute("alt");
		System.out.println("Alt Text: " + text1);

		String tagname = productImage.getTagName();
		System.out.println("Tag Name: " + tagname);

		String classAttr = productImage.getAttribute("class");
		System.out.println("Class Attribute: " + classAttr);

		String cssFont = productImage.getCssValue("font-family");
		System.out.println("CSS Font-Family: " + cssFont);

		Point location = productImage.getLocation();
		System.out.println("Location: " + location);
		System.out.println("X: " + location.getX());
		System.out.println("Y: " + location.getY());

		Dimension size = productImage.getSize();
		System.out.println("Size: " + size);
		System.out.println("Width: " + size.getWidth());
		System.out.println("Height: " + size.getHeight());

		//driver.close();
	}
}
