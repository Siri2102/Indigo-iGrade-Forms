package pageObjectRepoPBS;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class OverallOutComePage {
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	public OverallOutComePage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Static Text elements
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'OVERALL ASSESSMENT')]")
	private List<WebElement> overallAssessmentStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='COMPETENT']")
	private List<WebElement> competentStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='NOT YET COMPETENT']")
	private List<WebElement> notYetCompetentStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='REMARKS']")
	private List<WebElement> remarksStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'characters remaining')]")
	private List<WebElement> charactersRemainingStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Qualification')]")
	private WebElement qualificationStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='LVTO']")
	private List<WebElement> lVTOStaticText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'CAT')]")
	private List<WebElement> cAT_IIStaticText;

	// Radio buttons
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button')])[position() mod 2 = 1]")
	private List<WebElement> radioButtonsCompetent;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button')])[position() mod 2 = 0]")
	private List<WebElement> radioButtonsNotYetCompetent;

	@FindBy(xpath = "//XCUIElementTypeOther[@value='radio button, checked']")
	private List<WebElement> checkedRadioButtons;

	// Buttons
	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Save and Next']")
	private WebElement saveAndNextButton;

	// Qualification dropdowns
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Qualification:*']/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	private WebElement dropdownQualifications;

	// LVTO Yes/No
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='LVTO']/following-sibling::XCUIElementTypeOther[@name='Yes']")
	private List<WebElement> btnLvtoYesList;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='LVTO']/following-sibling::XCUIElementTypeOther[@name='No']")
	private List<WebElement> btnLvtoNoList;

	// CAT II Yes/No
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'CAT')]/following-sibling::XCUIElementTypeOther[@name='Yes']")
	private List<WebElement> btnCatIIYesList;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'CAT')]/following-sibling::XCUIElementTypeOther[@name='No']")
	private List<WebElement> btnCatIINoList;

	// Number of CAT II / III Approaches
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Number of CAT II / III Approaches']/following-sibling::XCUIElementTypeOther")
	private List<WebElement> lblCatIIApproachesCounts;

	// Remarks text fields
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'characters remaining')]//XCUIElementTypeTextView")
	private List<WebElement> remarksTextField;

	// ------------ Methods ------------

	public Map<String, Map<String, String>> assertOverallAssessmentElementsVisibleForBoth() {
		Map<String, Map<String, String>> result = new HashMap<>();
		for (int idx = 0; idx < 2; idx++) {
			Map<String, String> texts = new HashMap<>();
			utils.isElementDisplayed(overallAssessmentStaticText.get(idx), 10);
			texts.put("OverallAssessment", utils.getElementText(overallAssessmentStaticText.get(idx)));
			utils.isElementDisplayed(competentStaticText.get(idx), 1);
			texts.put("Competent", utils.getElementText(competentStaticText.get(idx)));
			utils.isElementDisplayed(notYetCompetentStaticText.get(idx), 1);
			texts.put("NotYetCompetent", utils.getElementText(notYetCompetentStaticText.get(idx)));
			utils.isElementDisplayed(remarksStaticText.get(idx), 1);
			texts.put("Remarks", utils.getElementText(remarksStaticText.get(idx)));
			utils.isElementDisplayed(charactersRemainingStaticText.get(idx), 1);
			texts.put("CharactersRemaining", utils.getElementText(charactersRemainingStaticText.get(idx)));
			utils.isElementDisplayed(lVTOStaticText.get(idx), 1);
			texts.put("LVTO", utils.getElementText(lVTOStaticText.get(idx)));
			utils.isElementDisplayed(cAT_IIStaticText.get(idx), 1);
			texts.put("CATII", utils.getElementText(cAT_IIStaticText.get(idx)));
			result.put(idx == 0 ? "LHS" : "RHS", texts);
		}
		return result;
	}

	public void qualificationText() {
		utils.isElementDisplayed(qualificationStaticText, 10);
		utils.getElementText(qualificationStaticText);
	}

	public boolean isRadioButtonPassSelected(int idx) {
		String value = utils.getAttribute(radioButtonsCompetent.get(idx), "value");
		return value != null && (value.contains("1") || value.contains("checked") || "true".equalsIgnoreCase(value));
	}

	public boolean isRadioButtonFailSelected(int idx) {
		String value = utils.getAttribute(radioButtonsNotYetCompetent.get(idx), "value");
		return value != null && (value.contains("1") || value.contains("checked") || "true".equalsIgnoreCase(value));
	}

	public boolean isCheckedRadioButtonSelected(int idx) {
		return checkedRadioButtons.size() > idx && checkedRadioButtons.get(idx).isDisplayed();
	}

	public void tapRadioButtonPass(int idx) {
		utils.tapOnElementUsingCenterCordinate(radioButtonsCompetent.get(idx));
	}

	public void tapRadioButtonFail(int idx) {
		utils.tapOnElementUsingCenterCordinate(radioButtonsNotYetCompetent.get(idx));
	}

	public void clickDiscardButton() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public void clickSaveAndNextButton() {
		utils.tapOnElementUsingCenterCordinate(saveAndNextButton);
	}

	public void openQualificationDropdown() {
		utils.tapOnElementUsingCenterCordinate(dropdownQualifications);

	}

	public void selectLvtoYes(int idx) {
		utils.tapOnElementUsingCenterCordinate(btnLvtoYesList.get(idx));
	}

	public void selectLvtoNo(int idx) {
		utils.tapOnElementUsingCenterCordinate(btnLvtoNoList.get(idx));
	}

	public void selectCatIIYes(int idx) {
		utils.tapOnElementUsingCenterCordinate(btnCatIIYesList.get(idx));
	}

	public void selectCatIINo(int idx) {
		utils.tapOnElementUsingCenterCordinate(btnCatIINoList.get(idx));
	}

	public void tapCatIIApproachCount(int sideIndex, int approachIndex) {
		int idx = (sideIndex == 0) ? approachIndex : 2 + approachIndex;
		utils.tapOnElementUsingCenterCordinate(lblCatIIApproachesCounts.get(idx));
	}

	public void enterRemarks(int idx, String text) {
		utils.sendKeys(remarksTextField.get(idx), text);
		utils.tapOnElementUsingCenterCordinate(remarksStaticText.get(0));
	}

	// ==== Popup & Alert Elements ====
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select qualification']")
	private WebElement pleaseSelectQualificationPopUp;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement popUpOkButton;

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

	@FindBy(xpath = "//XCUIElementTypeAlert[contains(@name,'Please enter a comment before submitting')]")
	private WebElement pleaseAddCommentPopup;

	// Preview popup
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Preview']")
	private WebElement previewHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Preview']/following-sibling:: XCUIElementTypeOther")
	private WebElement xIconPreview;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextPreview;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Cancel']")
	private WebElement cancelPreview;

	// Instructor Acknowledgement popup
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='INSTRUCTOR ACKNOWLEDGEMENT']")
	private WebElement instructorAcknowldgementHeader;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='X']")
	private WebElement xIconInstructorAcknowldgement;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit']")
	private WebElement submitInstructorAcknowldgement;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'hereby confirm that I have communicated')]")
	private WebElement instructorAcknowldgementPopUpContent;

	// ==== Main Form and Radio Method Examples ====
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

	public boolean isPleaseAddCommentDisplayed() {
		return utils.isElementDisplayed(pleaseAddCommentPopup, 2);
	}

	public String getPleaseSelectQualificationPopUpText() {
		return utils.getElementText(pleaseSelectQualificationPopUp);
	}

	public boolean isPreviewHeaderVisible() {
		return utils.isElementDisplayed(previewHeader, 10);
	}

	public void tapXIconPreview() {
		utils.tapOnElementUsingCenterCordinate(xIconPreview);
	}

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'SerializableStateInvariantMiddleware')])[last()]")
	private WebElement warningPopup1;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'4 A non-serializable value was detected in an action, in the path')])[last()]")
	private WebElement warningPopup2;

	public void tapNextPreview() {
		try {
			utils.clickCloseIcon(driver, warningPopup1);
			utils.clickCloseIcon(driver, warningPopup2);
		} catch (Exception e) {
			System.out.println("cancel icon not found for the below debug options");
		}
		System.out.println(nextPreview.getText());
		utils.tapOnElementUsingCenterCordinate(nextPreview);
	}

	public void tapCancelPreview() {
		utils.scrollDownToElementByText(cancelPreview.getText());
		utils.tapOnElementUsingCenterCordinate(cancelPreview);
	}

	public boolean isInstructorAcknowledgementHeaderVisible() {
		return utils.isElementDisplayed(instructorAcknowldgementHeader, 10);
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
