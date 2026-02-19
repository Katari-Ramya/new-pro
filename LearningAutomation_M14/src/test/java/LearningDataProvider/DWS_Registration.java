package LearningDataProvider;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageRepository.DWS_Home;

import PageRepository.DWS_Register;

public class DWS_Registration {

	@DataProvider
	public Object[][] RegisterData() {

		Object[][] data = new Object[6][6];

		// User 1 Details
		data[0][0] = true;
		data[0][1] = "Katari";
		data[0][2] = "Ramya";
		data[0][3] = "katariramya8998@gmail.com";
		data[0][4] = "Kr@my@46";
		data[0][5] = "Kr@my@46";

		// User 2 Details
		data[1][0] = true;
		data[1][1] = "Deepika";
		data[1][2] = "Katari";
		data[1][3] = "Deepika46798@gmail.com";
		data[1][4] = "Deepika@789";
		data[1][5] = "Deepika@789";

		// User 3 Details
		data[2][0] = true;
		data[2][1] = "Katari";
		data[2][2] = "Bujji";
		data[2][3] = "Bujjikatari75398@gmail.com";
		data[2][4] = "Bujji$159";
		data[2][5] = "Bujji$159";

		// User 4 Details
		data[3][0] = true;
		data[3][1] = "Mudraboyina";
		data[3][2] = "Vignesh";
		data[3][3] = "Vigneshviggi36998@gmail.com";
		data[3][4] = "Viggi@145";
		data[3][5] = "Viggi@145";

		// User 5 Details
		data[4][0] = true;
		data[4][1] = "AdiLakshmi";
		data[4][2] = "Mudraboyina";
		data[4][3] = "Luckylakshmi98@gmail.com";
		data[4][4] = "Lakshmi@753";
		data[4][5] = "Lakshmi@753";

		data[5][0] = true;
		data[5][1] = "subbu";
		data[5][2] = "Katari";
		data[5][3] = "subbusubbu9998@gmail.com";
		data[5][4] = "subbu@753";
		data[5][5] = "subbu@753";

		return data;

	}

	@Test(dataProvider = "RegisterData")
	public void DemoTest(boolean Gender, String FirstName, String LastName, String Email, String Password,
			String ConfirmPassword) {

		// Open the Browser
		WebDriver driver = new ChromeDriver();

		// Navigate to the application
		driver.get("https://demowebshop.tricentis.com/");

		// Create an object for DWS_HomePage
		DWS_Home homeobj = new DWS_Home(driver);

		// Use the webElement from POM class

		// Click on Register
		homeobj.getregisterlink().click();

		// Create an object for DWSRegistration
		DWS_Register regobj = new DWS_Register(driver);

		regobj.getgenderradiobtn().click();
		regobj.getfirstnametextfield().sendKeys(FirstName);
		regobj.getlastnametextfield().sendKeys(LastName);
		regobj.getemailtextfield().sendKeys(Email);
		regobj.getpasswordtextfield().sendKeys(Password);
		regobj.getconfirmpasswordtextfield().sendKeys(ConfirmPassword);
		regobj.getregisterbtn().click();

		System.out.println(Gender);
		System.out.println(FirstName);
		System.out.println(LastName);
		System.out.println(Email);
		System.out.println(Password);
		System.out.println(ConfirmPassword);

	}
}