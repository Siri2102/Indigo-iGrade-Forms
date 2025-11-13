package pageObjectRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class PendingGradingPage {
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public PendingGradingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// ========== TABLE HEADERS ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Curriculum']")
	private WebElement curriculumHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Lesson']")
	private WebElement lessonHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Sectors']")
	private WebElement sectorHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Trainees']")
	private WebElement traineesHeader;

	// Methods
	public Map<String, String> assertScheduleHeadersVisibleAndGetText() {
		Map<String, String> headersTextMap = new HashMap<>();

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

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Feedback']")
	private List<WebElement> btnsFeedback;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Feedback') and @visible='true']")
	private WebElement lblFeedbackPopupTitle;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Feedback']//XCUIElementTypeTextView")
	private WebElement txtFeedbackInput;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Feedback']//XCUIElementTypeOther[@name='Submit']")
	private WebElement btnFeedbackSubmit;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Feedback']//XCUIElementTypeOther[@name='Close']")
	private WebElement btnFeedbackClose;

	// "X" icon (top right of popup)
	@FindBy(xpath = "//XCUIElementTypeOther[@name='Feedback']//XCUIElementTypeOther[contains(@name,'X')]")
	private WebElement btnFeedbackXClose;

	// ===== Methods =====
	public boolean tapFeedbackButton() {
		try {
			utils.tapOnElementUsingCenterCordinate(btnsFeedback.get(0));
			return true;
		} catch (Exception e) {
			System.out.println("No Pending Grading List: " + e.getMessage());
			return false;
		}
	}

	public boolean isFeedbackPopupVisible() {
		return utils.isElementDisplayed(lblFeedbackPopupTitle, 5);
	}

	public void enterFeedbackText(String text) {
		utils.sendKeys(txtFeedbackInput, text);
	}

	public void tapFeedbackSubmit() {
		utils.tapOnElementUsingCenterCordinate(btnFeedbackSubmit);
	}

	public void tapFeedbackClose() {
		utils.tapOnElementUsingCenterCordinate(btnFeedbackClose);
	}

	public void tapFeedbackXClose() {
		utils.tapOnElementUsingCenterCordinate(btnFeedbackXClose);
	}

	// Alert message header: "Please enter feedback."
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please enter feedback')]")
	private WebElement alertFeedbackRequiredMessage;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='OK']")
	private WebElement btnAlertFeedbackOk;

	// Methods
	public boolean isFeedbackRequiredAlertVisible() {
		return utils.isElementDisplayed(alertFeedbackRequiredMessage, 2);
	}

	public String getFeedbackRequiredAlertMessage() {
		return utils.getElementText(alertFeedbackRequiredMessage);
	}

	public void clickFeedbackRequiredAlertOk() {
		utils.tapOnElementUsingCenterCordinate(btnAlertFeedbackOk);
	}

}