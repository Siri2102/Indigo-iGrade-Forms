package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class GradingModule {

	// ========== DRIVER & UTIL ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ========== CONSTRUCTOR ==========
	public GradingModule(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name, 'Back')])[last()]")
	private WebElement backButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextButton;

	// Methods
	public boolean isBackButtonVisible() {
		return utils.isElementDisplayed(backButton, 2);
	}

	public void tapBackButton() {
		utils.tapOnElementUsingCenterCordinate(backButton);
	}

	public boolean isDiscardButtonVisible() {
		return utils.isElementDisplayed(discardButton, 1);
	}

	public void tapDiscardButton() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public boolean isNextButtonVisible() {
		return utils.isElementDisplayed(nextButton, 1);
	}

	public void tapNextButton() {
		utils.tapOnElementUsingCenterCordinate(nextButton);
	}

	// Panels
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Discard Next')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Back 0.1 Pre-flight')]/XCUIElementTypeOther[contains(@name,'0.1 Pre-flight')]//XCUIElementTypeOther[contains(@name,'0.1 Pre-flight')]")
	private WebElement pre_FlightPanel;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Discard Next')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Back 0.1 Pre-flight')]/XCUIElementTypeOther[contains(@name,'0.1.1.3 In-Flight')]//XCUIElementTypeOther[contains(@name,'0.1.1.3 In-Flight')]")
	private WebElement in_FlightPanel;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Discard Next')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Back 0.1 Pre-flight')]/XCUIElementTypeOther[contains(@name,'0.1.1.4 Post-Flight')]//XCUIElementTypeOther[contains(@name,'0.1.1.4 Post-Flight')]")
	private WebElement post_FlightPanel;

	// Methods
	public void waitForPreFlightPanel() {
		utils.waitForVisibility(pre_FlightPanel, 5);
	}

	public boolean isPreFlightPanelDisplayed() {
		return utils.isElementDisplayed(pre_FlightPanel, 5);
	}

	public void waitForInFlightPanel() {
		utils.waitForVisibility(in_FlightPanel, 5);
	}

	public boolean isInFlightPanelDisplayed() {
		return utils.isElementDisplayed(in_FlightPanel, 5);
	}

	public void waitForPostFlightPanel() {
		utils.waitForVisibility(post_FlightPanel, 5);
	}

	public boolean isPostFlightPanelDisplayed() {
		return utils.isElementDisplayed(post_FlightPanel, 5);
	}

	public void tapPreFlightPanel() {
		utils.tapOnElementUsingCenterCordinate(pre_FlightPanel);
	}

	public void tapInFlightPanel() {
		utils.tapOnElementUsingCenterCordinate(in_FlightPanel);
	}

	public void tapPostFlightPanel() {
		utils.tapOnElementUsingCenterCordinate(post_FlightPanel);
	}

	@FindBy(xpath = "//XCUIElementTypeOther[@name='PRO']")
	private WebElement proSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='COM']")
	private WebElement comSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='FPA']")
	private WebElement fpaSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='FPM']")
	private WebElement fpmSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='LTW']")
	private WebElement ltwSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='PSD']")
	private WebElement psdSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='SAW']")
	private WebElement sawSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='WLM']")
	private WebElement wlmSection;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='KNO']")
	private WebElement knoSection;

	public Map<String, String> getTabTextsAfterAssertingVisibility() {
		Map<String, String> sectionText = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(proSection, 20), "'Pro Section' section is not visible");
		sectionText.put("proSection", utils.getElementText(proSection));

		Assert.assertTrue(utils.isElementDisplayed(comSection, 1), "'Com Section' section is not visible");
		sectionText.put("comSection", utils.getElementText(comSection));

		Assert.assertTrue(utils.isElementDisplayed(fpaSection, 1), "'Fpa Section' section is not visible");
		sectionText.put("fpaSection", utils.getElementText(fpaSection));

		Assert.assertTrue(utils.isElementDisplayed(fpmSection, 1), "'Fpm Section' section is not visible");
		sectionText.put("fpmSection", utils.getElementText(fpmSection));

		Assert.assertTrue(utils.isElementDisplayed(ltwSection, 20), "'Ltw Section' section is not visible");
		sectionText.put("ltwSection", utils.getElementText(ltwSection));

		Assert.assertTrue(utils.isElementDisplayed(psdSection, 1), "'Psd Section' section is not visible");
		sectionText.put("psdSection", utils.getElementText(psdSection));

		Assert.assertTrue(utils.isElementDisplayed(sawSection, 1), "'Saw Section' section is not visible");
		sectionText.put("sawSection", utils.getElementText(sawSection));

		Assert.assertTrue(utils.isElementDisplayed(wlmSection, 1), "'Wlm Section' section is not visible");
		sectionText.put("wlmSection", utils.getElementText(wlmSection));

		Assert.assertTrue(utils.isElementDisplayed(knoSection, 1), "'Kno Section' section is not visible");
		sectionText.put("knoSection", utils.getElementText(knoSection));

		return sectionText;
	}

	// Do you wish to maintain default grading popup
	@FindBy(xpath = "//XCUIElementTypeOther[@name='SAW']")
	private WebElement popupYesButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='WLM']")
	private WebElement popupNoButton;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Do you wish to maintain the default Grade')]")
	private WebElement popUpText;

	// Mehods
	public void waitForPopupText() {
		utils.waitForVisibility(popUpText, 5);
	}

	public boolean isPopupTextDisplayed() {
		return utils.isElementDisplayed(popUpText, 5);
	}

	public String getPopupText() {
		return utils.getElementText(popUpText);
	}

	public void tapPopupYesButton() {
		utils.waitForVisibility(popupYesButton, 5);
		popupYesButton.click();
	}

	public void tapPopupNoButton() {
		utils.waitForVisibility(popupNoButton, 5);
		popupNoButton.click();
	}

}
