package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_Register {
	// 1. WebElement Identification & Declaration

	@FindBy(id = "gender-female")
	private WebElement genderradiobtn;

	@FindBy(id = "FirstName")
	private WebElement firstnametextfield;

	@FindBy(id = "LastName")
	private WebElement lastnametextfield;

	@FindBy(id = "Email")
	private WebElement emailtextfield;

	@FindBy(id = "Password")
	private WebElement passwordtextfield;

	@FindBy(id = "ConfirmPassword")
	private WebElement confirmpasswordtextfield;

	@FindBy(id = "register-button")
	private WebElement registerbtn;

	// 2. WebElement Initialization

	public DWS_Register(WebDriver driver) {
		// TODO Auto-generated constructor stub
	
		PageFactory.initElements(driver, this);
	}
	
	// 3. WebElement Utilization
	
	public WebElement getgenderradiobtn() {
		return genderradiobtn;
	}
	
	public WebElement getfirstnametextfield() {
		return firstnametextfield;
	}
	
	public WebElement getlastnametextfield() {
		return lastnametextfield;
	}
	
	public WebElement getemailtextfield() {
		return emailtextfield;
	}
	
	public WebElement getpasswordtextfield() {
		return passwordtextfield;
	}
	
	public WebElement getconfirmpasswordtextfield() {
		return confirmpasswordtextfield;
	}
	
	public WebElement getregisterbtn() {
		return registerbtn;
	}
}
