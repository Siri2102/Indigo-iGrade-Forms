package pageObjectRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

/**
 * Page Object for Calendar page. Locators and methods for Calendar UI actions
 * (iOS only). All XPaths and element names are exactly as provided.
 */
public class CalenderPage {
	// ======= DRIVER & UTILS SETUP =======
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ======= CONSTRUCTOR =======
	/**
	 * Initializes PageFactory elements and utility class.
	 * 
	 * @param driver Singleton AppiumDriver instance from MobileDriverManager.
	 */
	public CalenderPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// ======= PAGE ELEMENT LOCATORS =======
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Hi')]/child::XCUIElementTypeOther[contains(@name,'Hi,')]/preceding-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther[1]")
	private WebElement humburgerMenu;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='Grading & Assessment']")
	private WebElement gradingAndAssesment;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Day']")
	private WebElement dayButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Week']")
	private WebElement weekButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Month']")
	private WebElement monthButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Year']")
	private WebElement yearButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Today']")
	private WebElement todayButton;

	@FindBy(xpath = "(//XCUIElementTypeOther[@name='Today']/following-sibling::XCUIElementTypeOther)[1]")
	private WebElement backwardArrow;

	@FindBy(xpath = "(//XCUIElementTypeOther[@name='Today']/following-sibling::XCUIElementTypeOther)[2]")
	private WebElement forwardArrow;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@label, 'selected You have entries for this day')]")
	private WebElement firstEventDay;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Calendar Event Viewer']/following-sibling::XCUIElementTypeOther[1]")
	private WebElement closeButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='PROCEED TO GRADING']")
	private WebElement proceedToGradingButton;

	// ======= UI ACTION METHODS =======

	// Check if the hamburger menu is visible
	public boolean isHamburgerMenuVisible() {
		return utils.isElementDisplayed(humburgerMenu, 1);
	}

	// Tap or click the hamburger menu
	public void tapHamburgerMenu() {
		utils.waitForElementToBeClickable(humburgerMenu,10);
		utils.tapOnElementUsingCenterCordinate(humburgerMenu);
	}

	// Check if the 'Grading & Assessment' button is visible
	public boolean isGradingAndAssessmentVisible() {
		return utils.isElementDisplayed(gradingAndAssesment, 1);
	}

	// Tap or click the 'Grading & Assessment' button
	public void tapGradingAndAssessment() {
		utils.tapOnElementUsingCenterCordinate(gradingAndAssesment);
	}

	// Check visibility and tap methods for Day, Week, Month, Year buttons
	public boolean isDayButtonVisible() {
		return utils.isElementDisplayed(dayButton, 1);
	}

	public void tapDayButton() {
		utils.tapOnElementUsingCenterCordinate(dayButton);
	}

	public boolean isWeekButtonVisible() {
		return utils.isElementDisplayed(weekButton, 1);
	}

	public void tapWeekButton() {
		utils.tapOnElementUsingCenterCordinate(weekButton);
	}

	public boolean isMonthButtonVisible() {
		return utils.isElementDisplayed(monthButton, 1);
	}

	public void tapMonthButton() {
		utils.tapOnElementUsingCenterCordinate(monthButton);
	}

	public boolean isYearButtonVisible() {
		return utils.isElementDisplayed(yearButton, 1);
	}

	public void tapYearButton() {
		utils.tapOnElementUsingCenterCordinate(yearButton);
	}

	// Today button visibility and tap
	public boolean isTodayButtonVisible() {
		return utils.isElementDisplayed(todayButton, 1);
	}

	public void tapTodayButton() {
		utils.tapOnElementUsingCenterCordinate(todayButton);
	}

	// Backward arrow visibility and tap
	public boolean isBackwardArrowVisible() {
		return utils.isElementDisplayed(backwardArrow, 1);
	}

	public void tapBackwardArrow() {
		utils.tapOnElementUsingCenterCordinate(backwardArrow);
	}

	// Forward arrow visibility and tap
	public boolean isForwardArrowVisible() {
		return utils.isElementDisplayed(forwardArrow, 1);
	}

	public void tapForwardArrow() {
		utils.tapOnElementUsingCenterCordinate(forwardArrow);
	}

	// First event day (special calendar day) visibility and tap
	public boolean isFirstEventDayVisible() {
		return utils.isElementDisplayed(firstEventDay, 1);
	}

	public void tapFirstEventDay() {
		utils.tapOnElementUsingCenterCordinate(firstEventDay);
	}

	// Close button in 'Calendar Event Viewer' visibility and tap
	public boolean isCloseButtonVisible() {
		return utils.isElementDisplayed(closeButton, 1);
	}

	public void tapCloseButton() {
		utils.tapOnElementUsingCenterCordinate(closeButton);
	}

	// Proceed to Grading button visibility and tap
	public boolean isProceedToGradingButtonVisible() {
		return utils.isElementDisplayed(proceedToGradingButton, 1);
	}

	public void tapProceedToGradingButton() {
		utils.tapOnElementUsingCenterCordinate(proceedToGradingButton);
	}

}
