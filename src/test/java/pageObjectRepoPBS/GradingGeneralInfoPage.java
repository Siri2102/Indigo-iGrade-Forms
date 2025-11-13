package pageObjectRepoPBS;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class GradingGeneralInfoPage {

	// ===== DRIVER & UTILS =====
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ===== CONSTRUCTOR =====
	public GradingGeneralInfoPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		// Initialize PageFactory elements
		PageFactory.initElements(driver, this);
	}

	// ===== STATIC LABELS =====
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Training Device')]")
	private WebElement trainingDeviceLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Registration No')]")
	private WebElement registrationNoLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Location')]")
	private WebElement locationLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Duration')]")
	private WebElement durationLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Scheduled Date')]")
	private WebElement scheduledDateLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Simulator Level')]")
	private WebElement simulatorLevelLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Aircraft Type')]")
	private WebElement aircraftTypeLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Designation')]")
	private List<WebElement> designationLabels;

	// ===== PANELS (Accordion-style) =====
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'MBT (Maneuver Based Training)')]/preceding-sibling::XCUIElementTypeOther//XCUIElementTypeOther[contains(@name,'LOFT (Line Oriented Flight Training)')])[last()]")
	private WebElement loftPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'LOFT (Line Oriented Flight Training)')]/following-sibling::XCUIElementTypeOther[contains(@name,'MBT (Maneuver Based Training)')])[last()]")
	private WebElement mbtPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'MBT (Maneuver Based Training)')]/following-sibling::XCUIElementTypeOther[contains(@name,'SBT (Scenario Based Training)')])[last()]")
	private WebElement sbtPanel;

	// ===== INPUT FIELDS =====
	@FindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'REGISTRATION NO')]")
	private WebElement registrationNoField;

	@FindBy(xpath = "(//XCUIElementTypeTextField[contains(@value,'')])[2]")
	private WebElement registrationNoFieldWithValue;

	// ===== SELECTORS / DROPDOWNS =====
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Location')]/following-sibling::XCUIElementTypeOther")
	private WebElement locationDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Duration')]/following-sibling::XCUIElementTypeOther")
	private WebElement durationDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Scheduled')]/preceding-sibling::XCUIElementTypeOther")
	private WebElement scheduledDatePicker;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Simulator')]/following-sibling::XCUIElementTypeOther")
	private WebElement simulatorLevelDropdown;

	// ===== ACTION BUTTONS =====
	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Save and Next']")
	private WebElement saveAndNextButton;

	// ===== POP-UP ELEMENTS =====
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please enter registration number')]")
	private WebElement enterRegistrationPopup;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement okButtonForPopup;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Do you wish to maintain the default Grade of 3')]")
	private WebElement maintainDefaultGradingPopup;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='No']")
	private WebElement noButtonForPopup;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='Yes']")
	private WebElement yesButtonForPopup;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Do you wish to maintain the default Grade')]")
	private WebElement maintainDefaultGradePopup;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Do you wish to maintain the default Grade')]")
	private WebElement pleaseAddCommentPopup;

	// ===== OB (Observation) POP-UP ELEMENTS =====
	@FindBy(xpath = "//XCUIElementTypeOther[@name='DONE']")
	private WebElement obDoneButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='X']")
	private WebElement obCloseButton;

	@FindBy(xpath = "//XCUIElementTypeStaticText[starts-with(@name, 'OB ') and contains(@name, '.')]")
	private List<WebElement> obRowLabels;

	@FindBy(xpath = "//XCUIElementTypeStaticText[starts-with(@name, 'OB ') and contains(@name, '.')]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther")
	private List<WebElement> obRemoveButtons;

	@FindBy(xpath = "//XCUIElementTypeTextView")
	private WebElement obCommentField;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='COMMENTS']")
	private WebElement obCommentStaticText;
	// ======== METHODS ========

	/**
	 * Asserts all static simulator booking fields are visible and returns their
	 * text in a map.
	 */
	public Map<String, String> assertSimulatorBookingStaticFields() {
		Map<String, String> staticFields = new LinkedHashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(trainingDeviceLabel, 10), "'Training Device' label is not visible");
		staticFields.put("Training Device", utils.getElementText(trainingDeviceLabel));

		Assert.assertTrue(utils.isElementDisplayed(registrationNoLabel, 1), "'Registration No' label is not visible");
		staticFields.put("Registration No", utils.getElementText(registrationNoLabel));

		Assert.assertTrue(utils.isElementDisplayed(locationLabel, 1), "'Location' label is not visible");
		staticFields.put("Location", utils.getElementText(locationLabel));

		Assert.assertTrue(utils.isElementDisplayed(durationLabel, 1), "'Duration' label is not visible");
		staticFields.put("Duration", utils.getElementText(durationLabel));

		Assert.assertTrue(utils.isElementDisplayed(scheduledDateLabel, 1), "'Scheduled Date' label is not visible");
		staticFields.put("Scheduled Date", utils.getElementText(scheduledDateLabel));

		Assert.assertTrue(utils.isElementDisplayed(simulatorLevelLabel, 1), "'Simulator Level' label is not visible");
		staticFields.put("Simulator Level", utils.getElementText(simulatorLevelLabel));

		Assert.assertTrue(utils.isElementDisplayed(aircraftTypeLabel, 1), "'Aircraft Type' label is not visible");
		staticFields.put("Aircraft Type", utils.getElementText(aircraftTypeLabel));

		// Handle multiple Designations (e.g., Captain, First Officer)
		int i = 1;
		for (WebElement designation : designationLabels) {
			Assert.assertTrue(utils.isElementDisplayed(designation, 1), "'Designation' label " + i + " is not visible");
			staticFields.put("Designation " + i, utils.getElementText(designation));
			i++;
		}

		return staticFields;
	}

	// ===== Panel Interaction Methods (Accordion) =====

	public void clickLoftPanel() {
		utils.tapOnElementUsingCenterCordinate(loftPanel);
	}

	public void getTextMBT() {
		System.out.println(utils.getElementText(mbtPanel));
	}

	public void getTextSBT() {
		System.out.println(utils.getElementText(sbtPanel));
	}

	public void scrollToAndClickMbtPanel() {
		String mbtLabel = "MBT (Maneuver Based Training)";
		utils.scrollDownToElementByText(mbtLabel);
		utils.waitForVisibility(mbtPanel, 10);
		utils.tapOnElementUsingCenterCordinate(mbtPanel);
	}

	public void scrollToAndClickSbtPanel() {
		String sbtLabel = "SBT (Scenario Based Training)";
		utils.scrollDownToElementByText(sbtLabel);
		utils.waitForVisibility(sbtPanel, 10);
		utils.tapOnElementUsingCenterCordinate(sbtPanel);
	}

	// ===== Registration Number Field Operations =====

	public void setRegistrationNo(String value) {
		registrationNoFieldWithValue.clear();
		registrationNoField.sendKeys(value);
		registrationNoLabel.click();
	}

	// ===== Dropdown Interactions =====

	public void clickLocationDropdown() {
		utils.tapOnElementUsingCenterCordinate(locationDropdown);
	}

	public void clickDurationDropdown() {
		utils.tapOnElementUsingCenterCordinate(durationDropdown);
	}

	public void clickScheduledDatePicker() {
		utils.tapOnElementUsingCenterCordinate(scheduledDatePicker);
	}

	public void clickSimulatorLevelDropdown() {
		utils.tapOnElementUsingCenterCordinate(simulatorLevelDropdown);
	}

	// ===== Action Buttons =====

	public void clickDiscardButton() {
		utils.scrollDownToElementByText(discardButton.getText());
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public void clickSaveAndNextButton() {
		utils.scrollDownToElementByText(saveAndNextButton.getText());
		utils.tapOnElementUsingCenterCordinate(saveAndNextButton);
	}

	// ===== Popup Buttons =====

	public void clickOkButtonForPopup() {
		utils.tapOnElementUsingCenterCordinate(okButtonForPopup);
	}

	public void clickNoButtonForPopup() {
		utils.tapOnElementUsingCenterCordinate(noButtonForPopup);
	}

	public void clickYesButtonForPopup() {
		utils.tapOnElementUsingCenterCordinate(yesButtonForPopup);
	}

	// ===== OB Pop-Up Interactions =====

	public void clickObDoneButton() {
		utils.tapOnElementUsingCenterCordinate(obDoneButton);
	}

	public void clickObCloseButton() {
		utils.tapOnElementUsingCenterCordinate(obCloseButton);
	}

	/**
	 * Returns the text of all OB Row Labels.
	 */
	public List<String> getObRowLabelTexts() {
		return obRowLabels.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	/**
	 * Verifies all OB Row Labels are displayed.
	 */
	public boolean areObRowLabelsDisplayed() {
		return obRowLabels.stream().allMatch(e -> utils.isElementDisplayed(e, 1));
	}

	// ===== Grade Selection Methods =====

	/**
	 * Finds rows for the given rowName dynamically.
	 *
	 * @param rowName e.g. "PRO", "COM"
	 * @return list of WebElements matching the grading row
	 */
	public List<WebElement> getRowsByNameForPanel(String rowName, String panelType) {
		String xpath;
		switch (panelType.toUpperCase()) {
		case "SBT":
			// For SBT panel, rows have an extra "N/O" segment
			xpath = "//XCUIElementTypeOther[@name='" + rowName + " N/O 1 2 3 4 5']";
			break;
		default:
			// For other panels, default to 5 segments
			xpath = "//XCUIElementTypeOther[@name='" + rowName + " 1 2 3 4 5']";
		}
		return driver.findElements(By.xpath(xpath));
	}

	/**
	 * Sequentially selects the specified grade on all rows with the given rowName.
	 * After selecting the grade, it clicks the corresponding OB Add & Remove
	 * buttons, enters comments, and clicks the Done button.
	 *
	 * @param rowName e.g. "PRO", "COM"
	 * @param grade   integer 1-5
	 */
	public void selectGradeForRowsSequentially(String rowName, int grade, String panelType)
			throws InterruptedException {
		waitForUIStabilization(500);
		List<WebElement> rows = getRowsByNameForPanel(rowName, panelType);
		if (rows.isEmpty()) {
			throw new RuntimeException("No rows found for: " + rowName + " in panel " + panelType);
		}

		// Determine total segments based on panel type (SBT has 6 segments including
		// "N/O")
		int totalSegments = panelType.equalsIgnoreCase("SBT") ? 6 : 5;

		for (WebElement row : rows) {
			// Tap the requested grade segment within the row element
			utils.clickOnSegment(driver, row, grade, totalSegments);

			// Wait for and get updated OB Add buttons
			List<WebElement> addButtons = waitForAddButtonsVisible();
			clickOnAddButton(addButtons);

			// Wait for and get updated OB Remove buttons
			List<WebElement> removeButtons = waitForRemoveButtonsVisible();
			clickOnRemoveButton(removeButtons);

			// Enter comments into OB comment field
			enterComments("adding comments");

			// Optional: tap on static OB comment text if required (comment out if
			// unnecessary)
			utils.tapOnElementUsingCenterCordinate(obCommentStaticText);

			// Tap the Done button to confirm selections
			utils.tapOnElementUsingCenterCordinate(obDoneButton);

			// Wait briefly for UI stability before next iteration
			waitForUIStabilization(500);
		}
	}

	// Helper: Get rows for given rowName and panelType
	public List<WebElement> getRowsByNameForPanel1(String rowName, String panelType) {
		String xpath;
		switch (panelType.toUpperCase()) {
		case "SBT":
			// SBT rows have an additional segment "N/O"
			xpath = "//XCUIElementTypeOther[@name='" + rowName + " 1 2 3 4 5 N/O']";
			break;
		default:
			// Default 5 segments for other panels
			xpath = "//XCUIElementTypeOther[@name='" + rowName + " 1 2 3 4 5']";
		}
		return driver.findElements(By.xpath(xpath));
	}

	// Helpers for waiting and clicking OB Add buttons
	private List<WebElement> waitForAddButtonsVisible() {
		By locator = By.xpath(
				"//XCUIElementTypeStaticText[starts-with(@name, 'OB ') and contains(@name, '.')]/parent::XCUIElementTypeOther/preceding-sibling::XCUIElementTypeOther");
		utils.waitForElementToBeClickable(locator, 10);
		List<WebElement> buttons = driver.findElements(locator);
		if (buttons.isEmpty()) {
			throw new RuntimeException("No OB Add buttons found after wait");
		}
		return buttons;
	}

	private void clickOnAddButton(List<WebElement> addButtons) {
		utils.waitForElementToBeClickable(addButtons.get(0), 10);
		utils.tapOnElementUsingCenterCordinate(addButtons.get(0));
	}

	// Helpers for waiting and clicking OB Remove buttons
	private List<WebElement> waitForRemoveButtonsVisible() {
		By locator = By.xpath(
				"//XCUIElementTypeStaticText[starts-with(@name, 'OB ') and contains(@name, '.')]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther");
		utils.waitForElementToBeClickable(locator, 10);
		List<WebElement> buttons = driver.findElements(locator);
		if (buttons.isEmpty()) {
			throw new RuntimeException("No OB Remove buttons found after wait");
		}
		return buttons;
	}

	private void clickOnRemoveButton(List<WebElement> removeButtons) {
		utils.waitForElementToBeClickable(removeButtons.get(0), 10);
		if (removeButtons.size() <= 1) {
			throw new RuntimeException("No OB Remove button at expected index 1");
		}
		utils.tapOnElementUsingCenterCordinate(removeButtons.get(1));
	}

	// Helper to enter comments in OB comment field
	private void enterComments(String comment) {
		utils.sendKeys(obCommentField, comment);
	}

	// Helper to wait for UI stabilization
	private void waitForUIStabilization(long millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException ignored) {
		}
	}

}
