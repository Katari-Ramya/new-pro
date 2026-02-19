package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Paymentpage {
	//identification and declaration
		@FindBy(id = "finish")
		private WebElement finishbutton;
		
		//initialization
		public Paymentpage(WebDriver driver) {
			PageFactory.initElements(driver,this);
			
		}

		//utilization
		public WebElement getfinishbutton() {
			return finishbutton;
		}

}
