package pageObjectRepoPBS;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class GradingCompletePage {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public GradingCompletePage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Please Sign Below Pop up
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please Sign Below')]")
	private WebElement pleaseSignBelowHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please Sign Below')]/following-sibling::XCUIElementTypeOther")
	private WebElement xIconPleaseSignBelow;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Signature Canvas']")
	private WebElement signatureTextField;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Clear']")
	private WebElement clearForPleaseSignBelow;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Save']")
	private WebElement saveForPleaseSignBelow;

	// Methods
	public boolean isPleaseSignBelowHeaderVisible() {
		return utils.isElementDisplayed(pleaseSignBelowHeader, 2);
	}

	public void tapXIconPleaseSignBelow() {
		utils.tapOnElementUsingCenterCordinate(xIconPleaseSignBelow);
	}

	public boolean isSignatureTextFieldVisible() {
		return utils.isElementDisplayed(signatureTextField, 1);
	}

	public void signOnSignatureTextField() {
		int startX = signatureTextField.getLocation().getX();
		int startY = signatureTextField.getLocation().getY();
		int width = signatureTextField.getSize().getWidth();
		int height = signatureTextField.getSize().getHeight();
		// Stylized points for your signature; adjust for your desired sign pattern
		int[][] points = new int[][] { { startX + width / 10, startY + height * 9 / 10 },
				{ startX + width / 3, startY + height / 5 }, { startX + width * 9 / 10, startY + height * 7 / 10 },
				{ startX + width / 2, startY + height / 2 }, { startX + width * 7 / 10, startY + height / 4 },
				{ startX + width / 5, startY + height * 3 / 5 }, { startX + width * 9 / 10, startY + height * 3 / 5 } };
		utils.performSignatureGesture(signatureTextField, points);
	}

	public void tapClearForPleaseSignBelow() {
		utils.tapOnElementUsingCenterCordinate(clearForPleaseSignBelow);
	}

	public void tapSaveForPleaseSignBelow() {
		utils.tapOnElementUsingCenterCordinate(saveForPleaseSignBelow);
	}

	// Save and Upload
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Click to save and upload']")
	private WebElement staticClickToSaveText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Click to save and upload']/following-sibling::XCUIElementTypeOther[contains(@name,'Complete Grading')]")
	private WebElement completeGradingButton;

	// Methods
	public boolean isStaticClickToSaveTextVisible() {
		return utils.isElementDisplayed(staticClickToSaveText, 2);
	}

	public String getStaticClickToSaveText() {
		return utils.getElementText(staticClickToSaveText);
	}

	public void tapCompleteGradingButton() {
		utils.tapOnElementUsingCenterCordinate(completeGradingButton);
	}

	public boolean isCompleteGradingButtonVisible() {
		return utils.isElementDisplayed(completeGradingButton, 2);
	}

	// Data Uploaded Successfully Pop Up
	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement okButton;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Data uploaded successfully!')]")
	private WebElement staticDataUploadedSuccessfullyText;

	// Methods
	public void clickOkButton() {
		utils.tapOnElementUsingCenterCordinate(okButton);
	}

	public boolean isDataUploadedSuccessfullyTextVisible() {
		return utils.isElementDisplayed(staticDataUploadedSuccessfullyText, 2);
	}

	public String getDataUploadedSuccessfullyText() {
		return utils.getElementText(staticDataUploadedSuccessfullyText);
	}

}
