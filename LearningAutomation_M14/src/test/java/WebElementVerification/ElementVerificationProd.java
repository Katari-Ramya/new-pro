package WebElementVerification;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementVerificationProd {

    public static void main(String[] args) {

        // 1. Open the Browser - Chrome
        WebDriver driver = new ChromeDriver();

        // Maximize the Browser
        driver.manage().window().maximize();

        // 2. Navigate to the Application via URL
        driver.get("https://www.saucedemo.com/");

        // 3. Verify the Page Title
        System.out.println("Title is: " + driver.getTitle());

        // 4. Identify the Elements using XPath Locator
        WebElement usernameField = driver.findElement(By.xpath("//input[@placeholder='Username']"));
        WebElement passwordField = driver.findElement(By.xpath("//input[@name='password']"));
        WebElement loginButton = driver.findElement(By.xpath("//input[@value='Login']"));

        // 5. Validate if Elements are Displayed and Enabled
        if (usernameField.isDisplayed() && usernameField.isEnabled()
                && passwordField.isDisplayed() && passwordField.isEnabled()
                && loginButton.isDisplayed() && loginButton.isEnabled()) {

            System.out.println("All elements are displayed and enabled.");
        } else {
            System.out.println("One or more elements are not displayed or not enabled.");
        }

        // 6. Perform Login Action
        usernameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        // 7. Identify 1st Product by Partial Text (e.g., "Backpack")
        WebElement firstProduct = driver.findElement(By.xpath("//div[contains(text(), 'Back')]"));
        validate_element(firstProduct);
        WebElement SecondProduct = driver.findElement(By.xpath("//div[contains(text(), 'Light')]"));
        validate_element(SecondProduct);
        WebElement ThirdProduct = driver.findElement(By.xpath("//div[contains(text(), 'Bolt')]"));
        validate_element(ThirdProduct);
        WebElement FourthProduct = driver.findElement(By.xpath("//div[contains(text(), 'Fleece')]"));
        validate_element(FourthProduct);
        WebElement FifthProduct = driver.findElement(By.xpath("//div[contains(text(), 'Onesie')]"));
        validate_element(FifthProduct);
        WebElement SixthProduct = driver.findElement(By.xpath("//div[contains(text(), 'Test.allTheThings() T-Shirt (Red)')]"));
        validate_element(SixthProduct);

        // 8. Close the browser
        driver.quit();
    }

    public static void validate_element(WebElement element) {

        // 1. Display Status
        System.out.println("Display Status: " + element.isDisplayed());

        // 2. Enabled Status
        System.out.println("Enabled Status: " + element.isEnabled());

        // 3. Text
        String text = element.getText();
        System.out.println("Text: " + text);

        // 4. Tag Name
        String tagName = element.getTagName();
        System.out.println("Tag Name: " + tagName);

        // 5. Class Attribute
        String classAttr = element.getAttribute("class");
        System.out.println("Class Attribute: " + classAttr);

        // 6. CSS Property
        String cssFont = element.getCssValue("font-family");
        System.out.println("Font CSS Value: " + cssFont);

        // 7. Location
        Point location = element.getLocation();
        System.out.println("Location: " + location);
        System.out.println("X: " + location.getX());
        System.out.println("Y: " + location.getY());

        // 8. Size
        Dimension size = element.getSize();
        System.out.println("Size: " + size);
        System.out.println("Width: " + size.getWidth());
        System.out.println("Height: " + size.getHeight());
    }
}
