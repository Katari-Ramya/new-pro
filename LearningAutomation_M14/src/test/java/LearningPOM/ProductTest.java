package LearningPOM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import PageRepository.CartPage;
import PageRepository.Checkoutpage;
import PageRepository.HomePage;
import PageRepository.Logoutpage;
import PageRepository.Paymentpage;
import PageRepository.Thankyoupage;
import PageRepository.loginpage;

public class ProductTest {
	@Test
	public void Addproduct() throws InterruptedException {
		
		
	//open the browser
	WebDriver driver = new ChromeDriver();
	
	//wait method
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	//navigate to application
	driver.get("https://www.saucedemo.com/");
	
	//create an object for pom class
	loginpage lpobj = new loginpage(driver);
	
	//use the WebElement from pom class
	//perform login
	//enter the username textfield
	lpobj.getusernametextfeild().sendKeys("standard_user");
	
	//enter the password textfield
		lpobj.getpasswordtextfeild().sendKeys("secret_sauce");
		
		//enter the login button
		lpobj.getloginbutton().click();
		
		
		//addproducts
		HomePage hmobj = new HomePage(driver);
		
		//
		hmobj.getFirstPrdname().click();
		
	//	hmobj.getsecondproduct().click();
		
	//	hmobj.getthirdproduct().click();
		
	//	hmobj.getfourthproduct().click();
		
	//	hmobj.getfifthproduct().click();
		
	//	hmobj.getsixthproduct().click();
		
	//	hmobj.getaddtocart().click();
		Thread.sleep(5000);
		
	// create productpage object
		Productpage ppobj = new Productpage();
		
		ppobj.getaddtocartbutton().click();
		
		ppobj.getcarticon().click();
		
		// create cartpage object
		CartPage cpobj = new CartPage(driver);
		
		cpobj.getcheckoutbutton().click();
		
		// create checkoutpage object
		Checkoutpage ckobj = new Checkoutpage(driver);
		
		ckobj.getfirstname().sendKeys("shirisha");
		
		ckobj.getlastname().sendKeys("allam");
		
		ckobj.getpostalcode().sendKeys("500072");
		
		ckobj.getcontinuebutton().click();
		
		// create paymentpage object
		Paymentpage pyobj = new Paymentpage(driver);
		pyobj.getfinishbutton().click();
		
		// create thankyou object
		Thankyoupage tkobj = new Thankyoupage(driver);
		tkobj.getbackhomebutton().click();
		
		//create logout object
		
		Logoutpage lgobj = new Logoutpage(driver);
		
		lgobj.gethamburger().click();
		
		lgobj.getlogoutbutton().click();
}
}
