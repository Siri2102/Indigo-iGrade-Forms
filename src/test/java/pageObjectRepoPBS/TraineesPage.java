package pageObjectRepoPBS;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;
import utilities.TestDataClass;

public class TraineesPage {
	// ========== DRIVER & UTIL ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ========== CONSTRUCTOR ==========
	public TraineesPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'ATR PBS IRPC Recurrent Sim Training and Check')]/following-sibling::XCUIElementTypeOther[contains(@name, 'ATR Practice Booking Session')]/following-sibling::XCUIElementTypeOther[contains(@name, 'Trainees')]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[contains(@name, 'Trainees')]")
	private WebElement traineesButton;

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

	// ========== TAB ELEMENTS ==========
	@FindBy(xpath = "//XCUIElementTypeButton[@name='Grading']")
	private WebElement gradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Pending Grading')]")
	private WebElement pendingGradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='Grading History']")
	private WebElement gradingHistoryTab;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='SLF HISTORY']")
	private WebElement slfHistoryTab;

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

		Assert.assertTrue(utils.isElementDisplayed(schDateHeader, 30), "'Sch. Date' header is not visible");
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
}