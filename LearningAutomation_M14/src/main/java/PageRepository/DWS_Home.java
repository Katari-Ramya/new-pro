package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_Home {
	
	// 1. WebElement Identification & Declaration
	
		@FindBy(partialLinkText = "Register")
		private WebElement registerlink;

		// 2. WebElement Initialization

		public DWS_Home(WebDriver driver){
			// TODO Auto-generated constructor stub
		 
			PageFactory.initElements(driver, this);
		}

		// 3. WebElement Utilization

		public WebElement getregisterlink() {
			return registerlink;
		}

}
