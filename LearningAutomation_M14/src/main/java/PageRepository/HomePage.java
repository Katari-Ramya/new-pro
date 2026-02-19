package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	// WebElement firstProduct Identification and Declaration
	@FindBy(xpath = "//div[text()='Sauce Labs Backpack']")
	private WebElement FirstPrd;

	// WebElement SecondProduct Identification and Declaration

	@FindBy(xpath = "//div[text()='Sauce Labs Bike Light']")
	private WebElement SecondPrd;

	// WebElement ThirdProduct Identification and Declaration

	@FindBy(xpath = "//div[text()='Sauce Labs Bolt T-Shirt']")
	private WebElement ThirdPrd;

	// WebElement fourthProduct Identification and Declaration

	@FindBy(xpath = "//div[text()='Sauce Labs Fleece Jacket']")
	private WebElement FourthPrd;

	// WebElement fifthProduct Identification and Declaration

	@FindBy(xpath = "//div[text()='Sauce Labs Onesie']")
	private WebElement FifthPrd;

	// WebElement SixthProduct Identification and Declaration

	@FindBy(xpath = "//div[text()='Test.allTheThings() T-Shirt (Red)']")
	private WebElement SixthPrd;

	// 2.WebElement Initialization
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// 3.WebElement Utilization

	public WebElement getFirstPrdname() {
		return FirstPrd;

	}
	// WebElement Utilization

	public WebElement getSecondPrdname() {
		return SecondPrd;

	}
	// WebElement Utilization

	public WebElement getThirdPrdname() {
		return ThirdPrd;

	}
	// WebElement Utilization

	public WebElement getFourthPrdname() {
		return FourthPrd;

	}
	// WebElement Utilization

	public WebElement getFifthPrdname() {
		return FifthPrd;

	}
	// WebElement Utilization

	public WebElement getSixthPrdname() {
		return SixthPrd;

	}

}
