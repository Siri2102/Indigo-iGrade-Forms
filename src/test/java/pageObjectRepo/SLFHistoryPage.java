package pageObjectRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class SLFHistoryPage {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public SLFHistoryPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Search input field for IGA Number
	@FindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'Search for IGA Number')]")
	private WebElement txtSearchIgaNumber;

	// "OK" button in the popup after searching for a non-existing IGA Number
	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement btnIgaNotFoundOk;

	// Alert popup for non-existing IGA Number
	@FindBy(xpath = "//XCUIElementTypeAlert[contains(@name,'The entered IGA Number does not exist')]")
	private WebElement alertIgaNotFound;

	// Suggestions dropdown/autocomplete for the search text field
	@FindBy(xpath = "//XCUIElementTypeOther[@name='text-input-outline']/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther")
	private WebElement suggestionListIgaNumber;

	// Methods
	public void enterIgaNumber(String igaNumber) {
		txtSearchIgaNumber.clear();
		utils.sendKeys(txtSearchIgaNumber, igaNumber);
	}

	public void selectIgaNumberFromSuggestions() {
		utils.tapOnElementUsingCenterCordinate(suggestionListIgaNumber);
	}

	public boolean isIgaNotFoundAlertVisible() {
		return utils.isElementDisplayed(alertIgaNotFound, 2);
	}

	public String getIgaNotFoundAlertText() {
		return utils.getElementText(alertIgaNotFound);
	}

	public void clickIgaNotFoundOk() {
		btnIgaNotFoundOk.click();
	}
	
	// View Button
		@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'View')])[last()]")
		private WebElement btnViewLast;

		@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Grading Details')]")
		private WebElement lblGradingDetailsPopupTitle;

		@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'NOT YET COMPETENT') or contains(@name,'COMPETENT')]")
		private WebElement lblGradingOutcome;

		@FindBy(xpath = "//XCUIElementTypeOther[@name='Share']")
		private WebElement btnShareCertificate;

		@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Grading Details')]/following-sibling::XCUIElementTypeOther")
		private WebElement btnGradingDetailsClose;

		public void clickLastViewButton() {
			btnViewLast.click();
		}

		public boolean isGradingDetailsPopupVisible() {
			return utils.isElementDisplayed(lblGradingDetailsPopupTitle, 5);
		}

		public boolean getGradingOutcomeText() {
			return utils.getElementText(lblGradingOutcome).contains("COMPETENT");
		}

		public void tapShareCertificate() {
			btnShareCertificate.click();
		}

		public void tapGradingDetailsClose() {
			btnGradingDetailsClose.click();
		}

}
