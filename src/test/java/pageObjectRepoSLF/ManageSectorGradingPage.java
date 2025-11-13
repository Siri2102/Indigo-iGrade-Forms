package pageObjectRepoSLF;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class ManageSectorGradingPage {
	// ========== DRIVER & UTIL ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ========== CONSTRUCTOR ==========
	public ManageSectorGradingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// No SLF History Pop up
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'has no SLF history.')]")
	private WebElement lblNoSlfHistoryHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Are you sure you want to')]")
	private WebElement lblNoSlfHistorySubHeader;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='NO']")
	private WebElement btnNoSlfHistoryPopupNo;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='YES']")
	private WebElement btnNoSlfHistoryPopupYes;

	// Methods
	public boolean isNoSlfHistoryHeaderDisplayed() {
		return utils.isElementDisplayed(lblNoSlfHistoryHeader, 5);
	}

	public String getNoSlfHistoryHeaderText() {
		return utils.getElementText(lblNoSlfHistoryHeader);
	}

	public boolean isNoSlfHistorySubHeaderDisplayed() {
		return utils.isElementDisplayed(lblNoSlfHistorySubHeader, 5);
	}

	public String getNoSlfHistorySubHeaderText() {
		return utils.getElementText(lblNoSlfHistorySubHeader);
	}

	public void clickNoSlfHistoryPopupNoButton() {
		utils.tapOnElementUsingCenterCordinate(btnNoSlfHistoryPopupNo);
	}

	public void clickNoSlfHistoryPopupYesButton() {
		utils.tapOnElementUsingCenterCordinate(btnNoSlfHistoryPopupYes);
	}

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Sector Informations')]")
	private WebElement sectorInformationsHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'SLF Sector Record:')]")
	private WebElement slfSectorRecordText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Total Sectors Completed:')]")
	private WebElement totalSectorsCompletedText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Designation -')]")
	private WebElement designationHeaderText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Total Sectors Completed')]")
	private WebElement totalSectorsCompletedLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Aircraft Type')]")
	private WebElement aircraftTypeText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Sector Details']")
	private WebElement sectorDetailsHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'No. of sectors selected for this SLF period')]")
	private WebElement noOfSectorsSelectedText;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'From')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Dep Date')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'Dep Date')]")
	private WebElement lblDepDate;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Dep Date')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Dep Date')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'From')]")
	private WebElement lblFrom;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'From')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'To *')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'To *')]")
	private WebElement lblTo;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Reg No')]")
	private WebElement lblRegNo;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Aircraft')])[2]")
	private WebElement lblAircraft;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Aircraft:')]\n"
			+ "    /following::XCUIElementTypeOther[contains(@name,'PF')]\n"
			+ "    //XCUIElementTypeOther[contains(@name,'PF')])[last()]")
	private WebElement rbtnPF;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Aircraft:')]\n"
			+ "    /following::XCUIElementTypeOther[contains(@name,'PM')]\n"
			+ "    //XCUIElementTypeOther[contains(@name,'PM')])[last()]")
	private WebElement rbtnPM;

	public Map<String, String> assertSLFGradingPageStaticTexts() {
		Map<String, String> assessmentTexts = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(sectorInformationsHeader, 10),
				"'Sector Informations' static text is not visible");
		assessmentTexts.put("SectorInformations", utils.getElementText(sectorInformationsHeader));

		Assert.assertTrue(utils.isElementDisplayed(slfSectorRecordText, 1),
				"'SLF Sector Record:' static text is not visible");
		assessmentTexts.put("SLFSectorRecord", utils.getElementText(slfSectorRecordText));

		Assert.assertTrue(utils.isElementDisplayed(totalSectorsCompletedText, 1),
				"'Total Sectors Completed:' static text is not visible");
		assessmentTexts.put("TotalSectorsCompleted", utils.getElementText(totalSectorsCompletedText));

		Assert.assertTrue(utils.isElementDisplayed(designationHeaderText, 1),
				"'Designation -' static text is not visible");
		assessmentTexts.put("Designation", utils.getElementText(designationHeaderText));

		Assert.assertTrue(utils.isElementDisplayed(totalSectorsCompletedLabel, 1),
				"'Total Sectors Completed' label is not visible");
		assessmentTexts.put("TotalSectorsCompletedLabel", utils.getElementText(totalSectorsCompletedLabel));

		Assert.assertTrue(utils.isElementDisplayed(aircraftTypeText, 1), "'Aircraft Type' static text is not visible");
		assessmentTexts.put("AircraftType", utils.getElementText(aircraftTypeText));

		Assert.assertTrue(utils.isElementDisplayed(sectorDetailsHeader, 1), "'Sector Details' header is not visible");
		assessmentTexts.put("SectorDetails", utils.getElementText(sectorDetailsHeader));

		Assert.assertTrue(utils.isElementDisplayed(noOfSectorsSelectedText, 1),
				"'No. of sectors selected for this SLF period' static text is not visible");
		assessmentTexts.put("NoOfSectorsSelected", utils.getElementText(noOfSectorsSelectedText));

		Assert.assertTrue(utils.isElementDisplayed(lblDepDate, 1), "'Dep Date' static text is not visible");
		assessmentTexts.put("DepDate", utils.getElementText(lblDepDate));

		Assert.assertTrue(utils.isElementDisplayed(lblFrom, 1), "'From' static text is not visible");
		assessmentTexts.put("From", utils.getElementText(lblFrom));

		Assert.assertTrue(utils.isElementDisplayed(lblTo, 1), "'To' static text is not visible");
		assessmentTexts.put("To", utils.getElementText(lblTo));

		Assert.assertTrue(utils.isElementDisplayed(lblRegNo, 1), "'Reg No' static text is not visible");
		assessmentTexts.put("RegNo", utils.getElementText(lblRegNo));

		Assert.assertTrue(utils.isElementDisplayed(lblAircraft, 1), "'Aircraft' static text is not visible");
		assessmentTexts.put("Aircraft", utils.getElementText(lblAircraft));

		Assert.assertTrue(utils.isElementDisplayed(rbtnPF, 1), "'PF' radio button is not visible");
		assessmentTexts.put("PF", utils.getElementText(rbtnPF));

		Assert.assertTrue(utils.isElementDisplayed(rbtnPM, 1), "'PM' radio button is not visible");
		assessmentTexts.put("PM", utils.getElementText(rbtnPM));

		return assessmentTexts;
	}

	// === Table Headers ===
	@FindBy(xpath = "//XCUIElementTypeOther[@name='A/C Type']")
	private WebElement acTypeHeader;

	@FindBy(xpath = "(//XCUIElementTypeOther[@name='PF'])[1]")
	private WebElement pfHeader;

	@FindBy(xpath = "(//XCUIElementTypeOther[@name='PM'])[1]")
	private WebElement pmHeader;

	// === Table Row Values ===
	@FindBy(xpath = "//XCUIElementTypeOther[@name='A320']")
	private WebElement acTypeA320Row;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='A321']")
	private WebElement acTypeA321Row;

	public Map<String, String> assertAircraftTableContents() {
		Map<String, String> tableData = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(acTypeHeader, 5), "'A/C Type' table header is not visible");
		tableData.put("ACTypeHeader", utils.getElementText(acTypeHeader));

		Assert.assertTrue(utils.isElementDisplayed(pfHeader, 5), "'PF' table header is not visible");
		tableData.put("PFHeader", utils.getElementText(pfHeader));

		Assert.assertTrue(utils.isElementDisplayed(pmHeader, 5), "'PM' table header is not visible");
		tableData.put("PMHeader", utils.getElementText(pmHeader));

		Assert.assertTrue(utils.isElementDisplayed(acTypeA320Row, 5), "'A320' row value is not visible");
		tableData.put("A320Row", utils.getElementText(acTypeA320Row));

		Assert.assertTrue(utils.isElementDisplayed(acTypeA321Row, 5), "'A321' row value is not visible");
		tableData.put("A321Row", utils.getElementText(acTypeA321Row));

		return tableData;
	}

	// Interactive Fileds
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'From')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Dep Date')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'Dep Date')]/following-sibling::XCUIElementTypeOther")
	private WebElement depDateInput;

	// send keys to this
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Dep Date')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'Dep Date')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'From')]/following-sibling::XCUIElementTypeOther")
	private WebElement fromField;
	// //XCUIElementTypeOther[@name='VVDN'] --> this xpath will locate that element
	// and have to click on this element here 'VVDN' we will be sending as key in
	// this case my script should work dynamically for this

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'From')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'From')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'To')]/following-sibling::XCUIElementTypeOther")
	private WebElement toField;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Reg No')]/following-sibling:: XCUIElementTypeOther")
	private WebElement regNoField;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Aircraft')])[2]/following-sibling::XCUIElementTypeOther")
	private WebElement aircraftTypeField;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Aircraft:')]/following::XCUIElementTypeOther[contains(@name,'PF')] //XCUIElementTypeOther[contains(@name,'PF')])[last()]/following-sibling::XCUIElementTypeOther")
	private WebElement pfRadioButton;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Aircraft:')]/following::XCUIElementTypeOther[contains(@name,'PM')] //XCUIElementTypeOther[contains(@name,'PM')])[last()]/following-sibling::XCUIElementTypeOther")
	private WebElement pmRadioButton;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Aircraft:')]\n"
			+ "    /parent::XCUIElementTypeOther\n" + "    /parent::XCUIElementTypeOther[contains(@name,'Aircraft:')]\n"
			+ "    /following-sibling::XCUIElementTypeOther)[last()]")
	private WebElement deleteRowButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextButton;

	// Methods
	// === GENERIC METHOD ===
	/**
	 * Selects a value in any searchable picker field (From, To, Aircraft, etc.).
	 *
	 * @param field the WebElement for the picker field
	 * @param value the value/text to select (e.g., "VVDN", "DEL", "A321")
	 */
	public void selectValueFromSearchablePicker(WebElement field, String value) {
		// 1. Tap the field to open the picker
		utils.waitForVisibility(field, 5);
		field.click();

		// 2. Clear and type the filter value
		field.clear(); // only works if field is text-editable
		field.sendKeys(value);

		// 3. Wait for the suggestion to appear dynamically using the given value
		By suggestionLocator = By.xpath("//XCUIElementTypeOther[@name='" + value + "']");
		utils.waitForElement(suggestionLocator, 5);

		// 4. Click the matching suggestion
		driver.findElement(suggestionLocator).click();
	}

	// === WRAPPER METHODS ===
	public void setFrom(String value) {
		selectValueFromSearchablePicker(fromField, value);
	}

	public void setTo(String value) {
		selectValueFromSearchablePicker(toField, value);
	}

	public void setAircraft(String value) {
		selectValueFromSearchablePicker(aircraftTypeField, value);
	}

	/**
	 * Sets the value in the 'Reg No' field.
	 *
	 * @param regNo the aircraft registration number (e.g., "VT-ABC")
	 */
	public void setRegNo(String regNo) {
		utils.waitForVisibility(regNoField, 5);
		regNoField.click();
		regNoField.clear();
		regNoField.sendKeys(regNo);
	}

	/**
	 * Selects the PF (Pilot Flying) radio button.
	 */
	public void selectPFRadioButton() {
		utils.waitForVisibility(pfRadioButton, 5);
		utils.tapOnElementUsingCenterCordinate(pfRadioButton);
	}

	/**
	 * Selects the PM (Pilot Monitoring) radio button.
	 */
	public void selectPMRadioButton() {
		utils.waitForVisibility(pmRadioButton, 5);
		utils.tapOnElementUsingCenterCordinate(pmRadioButton);
	}

	/**
	 * Checks if PF radio button is displayed.
	 *
	 * @return true if displayed within 5 seconds
	 */
	public boolean isPFRadioButtonDisplayed() {
		return utils.isElementDisplayed(pfRadioButton, 5);
	}

	/**
	 * Checks if PM radio button is displayed.
	 *
	 * @return true if displayed within 5 seconds
	 */
	public boolean isPMRadioButtonDisplayed() {
		return utils.isElementDisplayed(pmRadioButton, 5);
	}

	/**
	 * Gets PF radio button's text/value (UI label).
	 *
	 * @return the visible text of the PF radio button
	 */
	public String getPFRadioButtonText() {
		return utils.getElementText(pfRadioButton);
	}

	/**
	 * Gets PM radio button's text/value (UI label).
	 *
	 * @return the visible text of the PM radio button
	 */
	public String getPMRadioButtonText() {
		return utils.getElementText(pmRadioButton);
	}

	/**
	 * Clicks the Delete Row button in the table.
	 */
	public void clickDeleteRowButton() {
		utils.waitForVisibility(deleteRowButton, 5);
		utils.tapOnElementUsingCenterCordinate(deleteRowButton);
	}

	/**
	 * Clicks the 'Discard' button.
	 */
	public void tapDiscardButton() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	/**
	 * Clicks the 'Next' button.
	 */
	public void tapNextButton() {
		utils.tapOnElementUsingCenterCordinate(nextButton);
	}

}
