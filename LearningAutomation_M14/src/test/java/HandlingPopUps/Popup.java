package HandlingPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popup {

    public static void main(String[] args) throws InterruptedException {

        // 1️⃣ Open the Browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // 2️⃣ Navigate to the application
        driver.get("https://shoppersstack.com/");

        // 3️⃣ Click product (opens new window)
        WebElement element = driver.findElement(By.xpath("//span[text()='FOREVER 21  Casual Regular Sleeves Sol...']"));
        element.click();

        // 4️⃣ Store parent window ID
        String parentId = driver.getWindowHandle();

        // 5️⃣ Switch to product detail window
        Set<String> allWindows = driver.getWindowHandles();
        for (String winId : allWindows) {
            if (!winId.equals(parentId)) {
                driver.switchTo().window(winId);
                break;
            }
        }

        // 6️⃣ Click Compare button
        WebElement compare_button = driver.findElement(By.cssSelector("#compare"));
        

      

        // 8️⃣ Get all window handles again
        allWindows = driver.getWindowHandles();

        // 9️⃣ Close all child windows
        for (String winId : allWindows) {
        	int size = allWindows.size();
            if (!winId.equals(parentId)) {
                driver.switchTo().window(winId);
                System.out.println("Closing child window: " + driver.getTitle());
                driver.close();
            }
        }

        // 🔟 Switch back to parent window
        driver.switchTo().window(parentId);
        System.out.println("Back to parent window: " + driver.getTitle());
    }
}
