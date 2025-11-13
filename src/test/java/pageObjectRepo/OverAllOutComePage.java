package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class OverAllOutComePage {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public OverAllOutComePage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Static Texts
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'OVERALL ASSESSMENT')]")
	private WebElement overallAssessmentStaticText;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='GRADE']")
	private WebElement gradeStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='SATISFACTORY']")
	private WebElement satisfactoryStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='UNSATISFACTORY']")
	private WebElement unsatisfactoryStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='ADDITIONAL COMMENTS']")
	private WebElement additionalCommentStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'characters remaining')]")
	private WebElement charactersRemainingStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Qualification')]")
	private WebElement qualificationStaticText;

	public Map<String, String> assertOverallAssessmentElementsVisibleAndGetText() {
		Map<String, String> assessmentTexts = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(overallAssessmentStaticText, 10),
				"'Overall Assessment' static text is not visible");
		assessmentTexts.put("OverallAssessment", utils.getElementText(overallAssessmentStaticText));

		Assert.assertTrue(utils.isElementDisplayed(gradeStaticText, 1), "'Grade' static text is not visible");
		assessmentTexts.put("Grade", utils.getElementText(gradeStaticText));

		Assert.assertTrue(utils.isElementDisplayed(satisfactoryStaticText, 1), "'Pass' static text is not visible");
		assessmentTexts.put("Pass", utils.getElementText(satisfactoryStaticText));

		Assert.assertTrue(utils.isElementDisplayed(unsatisfactoryStaticText, 1), "'Fail' static text is not visible");
		assessmentTexts.put("Fail", utils.getElementText(unsatisfactoryStaticText));

		Assert.assertTrue(utils.isElementDisplayed(additionalCommentStaticText, 1),
				"'Additional Comments' static text is not visible");
		assessmentTexts.put("AdditionalComments", utils.getElementText(additionalCommentStaticText));

		Assert.assertTrue(utils.isElementDisplayed(charactersRemainingStaticText, 1),
				"'Characters Remaining' static text is not visible");
		assessmentTexts.put("CharactersRemaining", utils.getElementText(charactersRemainingStaticText));

		Assert.assertTrue(utils.isElementDisplayed(qualificationStaticText, 1),
				"'Qualification' static text is not visible");
		assessmentTexts.put("Qualification", utils.getElementText(qualificationStaticText));

		return assessmentTexts;
	}

	// Selection of radio button Pass / Fail Options
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button')])[1]")
	private WebElement radioButtonSatisfactory;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button')])[2]")
	private WebElement radioButtonUnsatisfactory;

	// Methods
	public boolean isRadioButtonPassSelected() {
		String value = utils.getAttribute(radioButtonSatisfactory, "value");
		return "1".equals(value) || "true".equalsIgnoreCase(value);
	}

	@FindBy(xpath = "//XCUIElementTypeOther[@value='radio button, checked']")
	private WebElement checkedRadioButton;

	public boolean isCheckedRadioButtonSelected() {
		String value = utils.getAttribute(checkedRadioButton, "value");
		return "radio button, checked".equalsIgnoreCase(value);
	}

	public boolean isRadioButtonFailSelected() {
		String value = utils.getAttribute(radioButtonUnsatisfactory, "value");
		return "1".equals(value) || "true".equalsIgnoreCase(value);
	}

	public void tapRadioButtonPass() {
		utils.tapOnElementUsingCenterCordinate(radioButtonSatisfactory);
	}

	public void tapRadioButtonFail() {
		utils.tapOnElementUsingCenterCordinate(radioButtonUnsatisfactory);
	}

	// Overall Competency Grading panel
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'OVERALL ASSESSMENT SATISFACTORY UNSATISFACTORY')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'OVERALL COMPETENCY GRADING')]/XCUIElementTypeOther[contains(@name,'OVERALL COMPETENCY GRADING')]")
	private WebElement overallCompetencyGradingPanel;

	// Methods
	public boolean isOverallCompetencyGradingPanelDisplayed() {
		return utils.isElementDisplayed(overallCompetencyGradingPanel, 5);
	}

	public void clickOverallCompetencyGradingPanel() {
		utils.tapOnElementUsingCenterCordinate(overallCompetencyGradingPanel);
	}

	// Interactive Fields
	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Save and Next']")
	private WebElement saveAndNextButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard Save and Next']/preceding-sibling::XCUIElementTypeOther[contains(@name,'Qualification:* Select')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name,'Select')]")
	private WebElement dropdownQualification;

	// Methods
	public void clickDiscardButton() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public void clickSaveAndNextButton() {
		utils.tapOnElementUsingCenterCordinate(saveAndNextButton);
	}

	public void openQualificationDropdown() {
		utils.tapOnElementUsingCenterCordinate(dropdownQualification);
	}

	public boolean isQualificationDropdownDisplayed() {
		return utils.isElementDisplayed(dropdownQualification, 5);
	}

	// Pop ups
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select qualification']")
	private WebElement pleaseSelectQualificationPopUp;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement popUpOkButton;

	public void tapPopUpOkButton() {
		utils.tapOnElementUsingCenterCordinate(popUpOkButton);
	}

	public boolean isPleaseSelectQualificationPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectQualificationPopUp, 1);
	}

	public String getPleaseSelectQualificationPopUpText() {
		return utils.getElementText(pleaseSelectQualificationPopUp);
	}

	// Reason for Delay Popup
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Reason for Delayed Grading:']")
	private WebElement headerOfDelayPopUp;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='X']")
	private WebElement xIconOfDelayPopUp;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit Comment Close']//XCUIElementTypeTextView")
	private WebElement addCommentForTheDelay;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit Comment']")
	private WebElement submitCommentForDelayPopUp;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Close']")
	private WebElement closeCommentForDelayPopUp;

	// Methods
	public boolean isHeaderOfDelayPopUpVisible() {
		return utils.isElementDisplayed(headerOfDelayPopUp, 2);
	}

	public void tapXIconOfDelayPopUp() {
		utils.tapOnElementUsingCenterCordinate(xIconOfDelayPopUp);
	}

	public void enterCommentForDelay(String comment) {
		utils.sendKeys(addCommentForTheDelay, comment);
	}

	public void tapSubmitCommentForDelayPopUp() {
		utils.tapOnElementUsingCenterCordinate(submitCommentForDelayPopUp);
	}

	public void tapCloseCommentForDelayPopUp() {
		utils.tapOnElementUsingCenterCordinate(closeCommentForDelayPopUp);
	}

	// Preview Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Preview']")
	private WebElement previewHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Preview']/following-sibling:: XCUIElementTypeOther")
	private WebElement xIconPreview;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextPreview;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Cancel']")
	private WebElement cancelPreview;

	// Methods
	public boolean isPreviewHeaderVisible() {
		return utils.isElementDisplayed(previewHeader, 2);
	}

	public void tapXIconPreview() {
		utils.tapOnElementUsingCenterCordinate(xIconPreview);
	}

	public void tapNextPreview() {
		utils.tapOnElementUsingCenterCordinate(nextPreview);
	}

	public void tapCancelPreview() {
		utils.tapOnElementUsingCenterCordinate(cancelPreview);
	}

	// Instructor Acknowldgement Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='INSTRUCTOR ACKNOWLEDGEMENT']")
	private WebElement instructorAcknowldgementHeader;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='X']")
	private WebElement xIconInstructorAcknowldgement;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit']")
	private WebElement submitInstructorAcknowldgement;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'hereby confirm that I have communicated')]")
	private WebElement instructorAcknowldgementPopUpContent;

	// Methods
	public boolean isInstructorAcknowledgementHeaderVisible() {
		return utils.isElementDisplayed(instructorAcknowldgementHeader, 2);
	}

	public void tapXIconInstructorAcknowledgement() {
		utils.tapOnElementUsingCenterCordinate(xIconInstructorAcknowldgement);
	}

	public void tapSubmitInstructorAcknowledgement() {
		utils.tapOnElementUsingCenterCordinate(submitInstructorAcknowldgement);
	}

	public String getInstructorAcknowledgementPopUpContentText() {
		return utils.getElementText(instructorAcknowldgementPopUpContent);
	}

}
