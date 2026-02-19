package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {

	// 1.WebElement Identification and Declaration
	@FindBy(id = "user-name")
	private WebElement usernametextfeild;

	@FindBy(id = "password")
	private WebElement passwordtextfeild;

	@FindBy(id = "login-button")
	private WebElement loginbutton;

	// 2.WebElement Intialization
	public loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// 3.WebElement Utilization

	public WebElement getusernametextfeild() {
		return usernametextfeild;

	}

	public WebElement getpasswordtextfeild() {
		return passwordtextfeild;

	}

	public WebElement getloginbutton() {
		return loginbutton;

	}

}
