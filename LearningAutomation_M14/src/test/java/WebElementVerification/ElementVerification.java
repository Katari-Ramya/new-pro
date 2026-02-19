package WebElementVerification;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1.Open the Browser

		WebDriver driver = new ChromeDriver();

		// 2.Navigate the Application via Url

		driver.get("https://www.saucedemo.com/");

		// 3.Identify the Element and Store it

		WebElement element = driver.findElement(By.cssSelector(".login_logo"));

		// 4.Validate the Element is Displayed

		System.out.println("Display Status :" + element.isDisplayed());

		// 5.Validate theElement is Enabled

		System.out.println("Display Status :" + element.isEnabled());

		// 6.Fetch the Text

		String text = element.getText();

		System.out.println("text");

		// 7.Fetch the TagName

		String tagname = element.getTagName();

		System.out.println(tagname);

		// 8.Fetch the Attribute

		String attributename = element.getAttribute("class");
		System.out.println(attributename);

		// 9.Fetch the Css Property

		String cssvalue = element.getCssValue("font-family");

		System.out.println(cssvalue);

		// 10.Fetch the Allignment or Location

		Point location = element.getLocation();
		System.out.println(location);
		System.out.println(element.getLocation().getX());
		System.out.println(element.getLocation().getY());

		// 11.Fetch the Size

		Dimension size = element.getSize();
		System.out.println(size);
		System.out.println(element.getSize().getWidth());
		System.out.println(element.getSize().getHeight());

		// 12.close the Browser

		driver.close();

	}

}
