package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class OffilineData {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public OffilineData(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Lesson Instructor Trainees Status']/following-sibling::XCUIElementTypeOther")
	private WebElement rowOfflineData;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Offline Data']")
	private WebElement lblOfflineDataHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Lesson']")
	private WebElement lblLessonColumn;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Instructor']")
	private WebElement lblInstructorColumn;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Trainees']")
	private WebElement lblTraineesColumn;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Status']")
	private WebElement lblStatusColumn;

	public Map<String, String> assertOfflineDataVisibleAndGetText() {
		Map<String, String> headersTextMap = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(lblOfflineDataHeader, 15), "'Curriculum' header is not visible");
		headersTextMap.put("CurriculumHeader", utils.getElementText(lblOfflineDataHeader));

		Assert.assertTrue(utils.isElementDisplayed(lblLessonColumn, 1), "'Lesson' header is not visible");
		headersTextMap.put("LessonHeader", utils.getElementText(lblLessonColumn));

		Assert.assertTrue(utils.isElementDisplayed(lblInstructorColumn, 1), "'Sector' header is not visible");
		headersTextMap.put("SectorHeader", utils.getElementText(lblInstructorColumn));

		Assert.assertTrue(utils.isElementDisplayed(lblTraineesColumn, 1), "'Trainees' header is not visible");
		headersTextMap.put("TraineesHeader", utils.getElementText(lblTraineesColumn));

		Assert.assertTrue(utils.isElementDisplayed(lblStatusColumn, 1), "'Trainees' header is not visible");
		headersTextMap.put("TraineesHeader", utils.getElementText(lblStatusColumn));

		return headersTextMap;
	}
	
	public void clickOnOfflineData() {
		utils.tapOnElementUsingCenterCordinate(rowOfflineData);
	}

}
