package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;
import utilities.TestDataClass;

/**
 * Page Object Model (POM) for the Grading page. Encapsulates tabs, headers,
 * table blocks, buttons, and actions.
 */
public class GradingPage {

	// ========== DRIVER & UTIL ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ========== CONSTRUCTOR ==========
	public GradingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// ========== TAB ELEMENTS ==========
	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Overall Outcome')]/preceding-sibling::XCUIElementTypeButton[contains(@name,'Grading')]")
	private WebElement gradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Pending Grading')]")
	private WebElement pendingGradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='Grading History']")
	private WebElement gradingHistoryTab;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='SLF HISTORY']")
	private WebElement slfHistoryTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Overall Outcome')]/preceding-sibling::XCUIElementTypeButton[contains(@name,'Grading')]/preceding-sibling::XCUIElementTypeButton")
	private WebElement homeIcon;

	// Methods
	public Map<String, String> getTabTextsAfterAssertingVisibility() {
		Map<String, String> tabTexts = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(gradingTab, 20), "'Grading' tab is not visible");
		tabTexts.put("GradingTab", utils.getElementText(gradingTab));

		Assert.assertTrue(utils.isElementDisplayed(pendingGradingTab, 1), "'Pending Grading' tab is not visible");
		tabTexts.put("PendingGradingTab", utils.getElementText(pendingGradingTab));

		Assert.assertTrue(utils.isElementDisplayed(gradingHistoryTab, 1), "'Grading History' tab is not visible");
		tabTexts.put("GradingHistoryTab", utils.getElementText(gradingHistoryTab));

		Assert.assertTrue(utils.isElementDisplayed(slfHistoryTab, 1), "'SLF HISTORY' tab is not visible");
		tabTexts.put("SlfHistoryTab", utils.getElementText(slfHistoryTab));

		return tabTexts;
	}

	// ========== TAB ACTIONS ==========
	public void clickOnHomeIcon() {
		utils.waitForVisibility(homeIcon, 10);
		utils.tapOnElementUsingCenterCordinate(homeIcon);
	}

	public void clickGradingTab() {
		utils.tapOnElementUsingCenterCordinate(gradingTab);
	}

	public void clickPendingGradingTab() {
		utils.tapOnElementUsingCenterCordinate(pendingGradingTab);
	}

	public void clickGradingHistoryTab() {
		utils.tapOnElementUsingCenterCordinate(gradingHistoryTab);
	}

	public void clickSlfHistoryTab() {
		utils.tapOnElementUsingCenterCordinate(slfHistoryTab);
	}

	// ========== PAGE HEADER ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Training Scheduled Lessons']")
	private WebElement pageHeader;

	// Methods
	public boolean isPageHeaderVisible() {
		return utils.isElementDisplayed(pageHeader, 1);
	}

	public String getPageHeaderText() {
		return utils.getElementText(pageHeader);
	}

	// ========== TABLE HEADERS ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Sch. Date']")
	private WebElement schDateHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Device']")
	private WebElement deviceHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Curriculum']")
	private WebElement curriculumHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Lesson']")
	private WebElement lessonHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Sector']")
	private WebElement sectorHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Trainees']")
	private WebElement traineesHeader;

	// Methods
	public Map<String, String> assertScheduleHeadersVisibleAndGetText() {
		Map<String, String> headersTextMap = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(schDateHeader, 10), "'Sch. Date' header is not visible");
		headersTextMap.put("SchDateHeader", utils.getElementText(schDateHeader));

		Assert.assertTrue(utils.isElementDisplayed(deviceHeader, 1), "'Device' header is not visible");
		headersTextMap.put("DeviceHeader", utils.getElementText(deviceHeader));

		Assert.assertTrue(utils.isElementDisplayed(curriculumHeader, 1), "'Curriculum' header is not visible");
		headersTextMap.put("CurriculumHeader", utils.getElementText(curriculumHeader));

		Assert.assertTrue(utils.isElementDisplayed(lessonHeader, 1), "'Lesson' header is not visible");
		headersTextMap.put("LessonHeader", utils.getElementText(lessonHeader));

		Assert.assertTrue(utils.isElementDisplayed(sectorHeader, 1), "'Sector' header is not visible");
		headersTextMap.put("SectorHeader", utils.getElementText(sectorHeader));

		Assert.assertTrue(utils.isElementDisplayed(traineesHeader, 1), "'Trainees' header is not visible");
		headersTextMap.put("TraineesHeader", utils.getElementText(traineesHeader));

		return headersTextMap;
	}

	// ========== REFRESH BUTTON ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Training Scheduled Lessons']/following::XCUIElementTypeOther[@name][1]")
	private WebElement refreshButton;

	// Methods
	public boolean isRefreshButtonVisible() {
		return utils.isElementDisplayed(refreshButton, 1);
	}

	public void tapRefreshButton() {
		utils.tapOnElementUsingCenterCordinate(refreshButton);
	}

	// ========== AFTER CLICKING ON TRAINEE BUTTON ==========
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name, 'Back')])[last()]")
	private WebElement backButton;

	@FindBy(xpath = "(//XCUIElementTypeOther[starts-with(@name, 'Grade')])[2]")
	private WebElement gradeButton;

	// Methods
	public boolean isBackButtonVisible() {
		return utils.isElementDisplayed(backButton, 1);
	}

	public void tapBackButton() {
		utils.tapOnElementUsingCenterCordinate(backButton);
	}

	public boolean isGradeButtonVisible() {
		return utils.isElementDisplayed(gradeButton, 1);
	}

	public void tapGradeButton() {
		utils.tapOnElementUsingCenterCordinate(gradeButton);
	}

	// ========== DYNAMIC ACTION ==========
	public boolean clickGradeButton() {
		// Read curriculum and lesson names from properties
		String curriculumName = TestDataClass.getProperty("curriculumName");
		String lessonName = TestDataClass.getProperty("lessonName");

		// Anchor text for scrolling, can be lessonName or curriculumName depending on
		// UI
		String anchorText = lessonName;

		// Build XPath dynamically by replacing fixed strings with variables
		String gradeXpath = "//XCUIElementTypeOther[contains(@name,'" + curriculumName + "')]"
				+ "/following-sibling::XCUIElementTypeOther[contains(@name, '" + lessonName + "')]"
				+ "/following::XCUIElementTypeOther[contains(@name, 'Grade')]"
				+ "/child::XCUIElementTypeOther[contains(@name, 'Grade')]"
				+ "/child::XCUIElementTypeOther[contains(@name, 'Grade')]"
				+ "/child::XCUIElementTypeOther[contains(@name, 'Grade')]";

		System.out.println("Trying XPath: " + gradeXpath);

		// Call your scrolling and tapping utility method (adjust params as needed)
		boolean tapped = utils.findAndTapDynamicElementWithScroll(gradeXpath, anchorText, 10);

		if (tapped) {
			System.out.println("Successfully tapped the Grade button.");
		} else {
			System.err.println("Failed to tap the Grade button.");
		}

		return tapped;
	}

	// Popup IGrade Indigo
	@FindBy(xpath = "//XCUIElementTypeButton[@name='Yes']")
	private WebElement btnPopupOk;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='No']")
	private WebElement btnPopupNo;

	@FindBy(xpath = "//XCUIElementTypeAlert[@name='iGrade_Indigo']")
	private WebElement lblPopUp;

	public void clickOnOkBtnPopup() {
		utils.tapOnElementUsingCenterCordinate(btnPopupOk);
	}

	public void clickOnNoBtnPopup() {
		utils.tapOnElementUsingCenterCordinate(btnPopupOk);
	}

	public void iGrade_IndigoAlert() {
		utils.waitForElementToBeClickable(btnPopupOk, 3);
	}
}
