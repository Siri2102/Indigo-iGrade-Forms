package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

/**
 * Page Object Model for the "Trainee Grading" Page in the app. Supports iOS
 * (XCUITest/Appium).
 */
public class TraineeGradingPage {

	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public TraineeGradingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// ========== Pop Ups ==========
	@FindBy(xpath = "//XCUIElementTypeButton[@name='Yes']")
	private WebElement certifyPopUpYesButton;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='No']")
	private WebElement certifyPopUpNoButton;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Certified that I,')]")
	private WebElement certifyPopUpHeader;

	// Methods
	public boolean isCertifyPopUpHeaderVisible() {
		return utils.isElementDisplayed(certifyPopUpHeader, 5);
	}

	public String getCertifyPopUpHeaderText() {
		return utils.getElementText(certifyPopUpHeader);
	}

	public void tapCertifyPopUpYesButton() {
		utils.tapOnElementUsingCenterCordinate(certifyPopUpYesButton);
	}

	public boolean isCertifyPopUpYesButtonVisible() {
		return utils.isElementDisplayed(certifyPopUpYesButton, 1);
	}

	public void tapCertifyPopUpNoButton() {
		utils.tapOnElementUsingCenterCordinate(certifyPopUpNoButton);
	}

	public boolean isCertifyPopUpNoButtonVisible() {
		return utils.isElementDisplayed(certifyPopUpNoButton, 1);
	}

	// ========== Static Texts ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Nature of Duty')]")
	private WebElement natureOfDutyText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Registration No')]")
	private WebElement registrationNoText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Type of check')]")
	private WebElement typeOfCheckText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Type of Approach')]")
	private WebElement typeOfApproachText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Scheduled Date')]")
	private WebElement scheduledDateText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Test on')]")
	private WebElement testOnText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Take off time (UTC)')]")
	private WebElement takeOffTimeText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Landing time (UTC)')]")
	private WebElement landingTimeText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Time Duration')]")
	private WebElement timeDurationText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(TakeOff)')]")
	private WebElement day_nightTakeOffText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(Landing)')]")
	private WebElement day_nightLandingText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Seat Occupied')]")
	private WebElement seatOccupiedText;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Aeroplane Type')]")
	private WebElement aeroplaneTypeText;

	public Map<String, String> assertAndGetFlightDetailTexts() {
		Map<String, String> flightDetailsMap = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(natureOfDutyText, 5), "'Nature of Duty' text is not visible");
		flightDetailsMap.put("NatureOfDuty", utils.getElementText(natureOfDutyText));

		Assert.assertTrue(utils.isElementDisplayed(registrationNoText, 1), "'Registration No' text is not visible");
		flightDetailsMap.put("RegistrationNo", utils.getElementText(registrationNoText));

		Assert.assertTrue(utils.isElementDisplayed(typeOfCheckText, 1), "'Type of check' text is not visible");
		flightDetailsMap.put("TypeOfCheck", utils.getElementText(typeOfCheckText));

		Assert.assertTrue(utils.isElementDisplayed(typeOfApproachText, 1), "'Type of Approach' text is not visible");
		flightDetailsMap.put("TypeOfApproach", utils.getElementText(typeOfApproachText));

		Assert.assertTrue(utils.isElementDisplayed(scheduledDateText, 1), "'Scheduled Date' text is not visible");
		flightDetailsMap.put("ScheduledDate", utils.getElementText(scheduledDateText));

		Assert.assertTrue(utils.isElementDisplayed(testOnText, 1), "'Test on' text is not visible");
		flightDetailsMap.put("TestOn", utils.getElementText(testOnText));

		Assert.assertTrue(utils.isElementDisplayed(takeOffTimeText, 1), "'Take off time (UTC)' text is not visible");
		flightDetailsMap.put("TakeOffTime", utils.getElementText(takeOffTimeText));

		Assert.assertTrue(utils.isElementDisplayed(landingTimeText, 1), "'Landing time (UTC)' text is not visible");
		flightDetailsMap.put("LandingTime", utils.getElementText(landingTimeText));

		Assert.assertTrue(utils.isElementDisplayed(timeDurationText, 1), "'Time Duration' text is not visible");
		flightDetailsMap.put("TimeDuration", utils.getElementText(timeDurationText));

		Assert.assertTrue(utils.isElementDisplayed(day_nightTakeOffText, 1),
				"'Day/Night(TakeOff)' text is not visible");
		flightDetailsMap.put("DayNightTakeOff", utils.getElementText(day_nightTakeOffText));

		Assert.assertTrue(utils.isElementDisplayed(day_nightLandingText, 1),
				"'Day/Night(Landing)' text is not visible");
		flightDetailsMap.put("DayNightLanding", utils.getElementText(day_nightLandingText));

		Assert.assertTrue(utils.isElementDisplayed(seatOccupiedText, 1), "'Seat Occupied' text is not visible");
		flightDetailsMap.put("SeatOccupied", utils.getElementText(seatOccupiedText));

		Assert.assertTrue(utils.isElementDisplayed(aeroplaneTypeText, 1), "'Aeroplane Type' text is not visible");
		flightDetailsMap.put("AeroplaneType", utils.getElementText(aeroplaneTypeText));

		return flightDetailsMap;
	}

	// Information Icon
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Designation')]/following-sibling::XCUIElementTypeOther[contains(@name,'CA-42 CBTA')]/XCUIElementTypeOther[contains(@name,'CA-42 CBTA')]")
	private WebElement informationIcon;

	// Methods
	public void waitForInformationIcon() {
		utils.waitForVisibility(informationIcon, 5); // Assuming it appears quickly
	}

	public boolean isInformationIconDisplayed() {
		return utils.isElementDisplayed(informationIcon, 5);
	}

	public void clickInformationIcon() {
		utils.tapOnElementUsingCenterCordinate(informationIcon);
	}

	// ========== Radio Buttons ==========
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button, not checked')])[1]")
	private WebElement pmRadioButton;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button, not checked')])[2]")
	private WebElement pfRadioButton;

	// Methods
	public boolean isPmRadioButtonVisible() {
		return utils.isElementDisplayed(pmRadioButton, 1);
	}

	public boolean isPfRadioButtonVisible() {
		return utils.isElementDisplayed(pfRadioButton, 1);
	}

	public void tapPmRadioButton() {
		utils.tapOnElementUsingCenterCordinate(pmRadioButton);
	}

	public void tapPfRadioButton() {
		utils.tapOnElementUsingCenterCordinate(pfRadioButton);
	}

	// Check if radio button is selected
	public boolean isPmRadioButtonSelected() {
		// Usually radio buttons have 'value' attribute that changes to 'radio button,
		// checked' or similar
		String value = pmRadioButton.getAttribute("value");
		return value != null && value.contains("checked");
	}

	public boolean isPfRadioButtonSelected() {
		String value = pfRadioButton.getAttribute("value");
		return value != null && value.contains("checked");
	}

	// Interactive Fields
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Registration No')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'REGISTRATION NO')]")
	private WebElement registartionFieldValue;

	@FindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'ILZ')]")
	private WebElement clearRegistartionFieldValue;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Type of check')]/following-sibling::XCUIElementTypeOther[contains(@name,'Select')]")
	private WebElement typeOfCheckDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Type of Approach')]/following-sibling::XCUIElementTypeOther[contains(@name,'Select')]")
	private WebElement typeOfApprrochDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'From')]/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement fromFieldValue;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'To')]/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement toFieldValue;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Scheduled Date')]/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement scheduledDateInput;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Take off time (UTC)')]/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement takeOffTimeUtcInput;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Landing time (UTC)')]/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement landingTimeUtcInput;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(TakeOff)')]\n"
			+ "  /following-sibling::XCUIElementTypeOther[contains(@name,'N/A')]\n"
			+ "  /XCUIElementTypeOther[2]/XCUIElementTypeOther[1]")
	private WebElement dayNightTakeOffOptionDay;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(TakeOff)')]\\n\"\n"
			+ "			+ \"  /following-sibling::XCUIElementTypeOther[contains(@name,'N/A')]\\n\"\n"
			+ "			+ \"  /XCUIElementTypeOther[2]/XCUIElementTypeOther[2]")
	private WebElement dayNightTakeOffOptionNight;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(TakeOff)')]\\n\"\n"
			+ "			+ \"  /following-sibling::XCUIElementTypeOther[contains(@name,'N/A')]\\n\"\n"
			+ "			+ \"  /XCUIElementTypeOther[2]/XCUIElementTypeOther[3]")
	private WebElement dayNightTakeOffOptionNA;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(Landing)')]\n"
			+ "  /following-sibling::XCUIElementTypeOther[contains(@name,'N/A')]\n"
			+ "  /XCUIElementTypeOther[2]/XCUIElementTypeOther[1]")
	private WebElement dayNightLandingOptionDay;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(Landing)')]\n"
			+ "  /following-sibling::XCUIElementTypeOther[contains(@name,'N/A')]\n"
			+ "  /XCUIElementTypeOther[2]/XCUIElementTypeOther[2]")
	private WebElement dayNightLandingOptionNight;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Day/Night(Landing)')]\n"
			+ "  /following-sibling::XCUIElementTypeOther[contains(@name,'N/A')]\n"
			+ "  /XCUIElementTypeOther[2]/XCUIElementTypeOther[3]")
	private WebElement dayNightLandingOptionNA;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Seat Occupied')]/following-sibling::XCUIElementTypeOther[contains(@name,'Select')]")
	private WebElement seatoccupiedDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Aeroplane Type')]/following-sibling::XCUIElementTypeOther[contains(@name,'Select')]")
	private WebElement aeroplaneTypeDropdown;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement NextButton;

	// Mthods
	public void selectAeroplaneType() {
		utils.tapOnElementUsingCenterCordinate(aeroplaneTypeDropdown);
		// Add selection logic if dropdown options appear here
	}

	public void selectRegistrationFieldValue(String regNo) {
		utils.sendKeys(registartionFieldValue, regNo);
	}

	public void clearRegistrationFieldValue() {
		// clearRegistartionFieldValue has same locator as registrationFieldValue,
		// if intended different, confirm locator, else:
		utils.sendKeys(clearRegistartionFieldValue, ""); // clear input by sending empty text
	}

	// ----------- Type of Check -------------

	public void selectTypeOfCheck() {
		utils.tapOnElementUsingCenterCordinate(typeOfCheckDropdown);
		// Add more logic to select value here
	}

	// ----------- Type of Approach -------------

	public void selectTypeOfApproach() {
		utils.tapOnElementUsingCenterCordinate(typeOfApprrochDropdown);
	}

	// ----------- From and To fields -------------

	public String getFromFieldValue() {
		return utils.getElementText(fromFieldValue);
	}

	public String getToFieldValue() {
		return utils.getElementText(toFieldValue);
	}

	// ----------- Date and Time Inputs -------------

	public void setScheduledDate(String date) {
		utils.sendKeys(scheduledDateInput, date);
	}

	public void setTakeOffTimeUtc(String dateTime) {
		utils.sendKeys(takeOffTimeUtcInput, dateTime);
	}

	public void setLandingTimeUtc(String dateTime) {
		utils.sendKeys(landingTimeUtcInput, dateTime);
	}

	// ----------- Day/Night TakeOff Options -------------

	public void selectDayNightTakeOffDay() {
		utils.tapOnElementUsingCenterCordinate(dayNightTakeOffOptionDay);
	}

	public void selectDayNightTakeOffNight() {
		utils.tapOnElementUsingCenterCordinate(dayNightTakeOffOptionNight);
	}

	public void selectDayNightTakeOffNA() {
		utils.tapOnElementUsingCenterCordinate(dayNightTakeOffOptionNA);
	}

	// ----------- Day/Night Landing Options -------------

	public void selectDayNightLandingDay() {
		utils.tapOnElementUsingCenterCordinate(dayNightLandingOptionDay);
	}

	public void selectDayNightLandingNight() {
		utils.tapOnElementUsingCenterCordinate(dayNightLandingOptionNight);
	}

	public void selectDayNightLandingNA() {
		utils.tapOnElementUsingCenterCordinate(dayNightLandingOptionNA);
	}

	// ----------- Seat Occupied Dropdown -------------

	public void selectSeatOccupied() {
		utils.tapOnElementUsingCenterCordinate(seatoccupiedDropdown);
	}

	// ----------- Buttons -------------

	public void tapDiscard() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public void tapNext() {
		utils.tapOnElementUsingCenterCordinate(NextButton);
	}

	// Pop Ups
	// Nature Of Duty Pop Up
	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement btnOkPopup;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please select nature of duty')]")
	private WebElement txtPopupNatureOfDutyMessage;

	// Methods
	public void clickOkPopup() {
		utils.tapOnElementUsingCenterCordinate(btnOkPopup);
	}

	public String getPopupNatureOfDutyMessage() {
		return utils.getElementText(txtPopupNatureOfDutyMessage);
	}

	public boolean isPopupNatureOfDutyMessageDisplayed() {
		return utils.isElementDisplayed(txtPopupNatureOfDutyMessage, 1);
	}

	public void waitForPopupNatureOfDutyMessage() {
		utils.waitForVisibility(txtPopupNatureOfDutyMessage, 1);
	}

	public void waitForOkPopupButton() {
		utils.waitForVisibility(btnOkPopup, 1);
	}

	// Registration Number Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please enter registration no']")
	private WebElement pleaseEnterRegistraionNoPopUp;

	// Methods
	public boolean isPleaseEnterRegistrationNoPopUpDisplayed() {
		return utils.isElementDisplayed(pleaseEnterRegistraionNoPopUp, 1);
	}

	public String getPleaseEnterRegistrationNoPopUpText() {
		return utils.getElementText(pleaseEnterRegistraionNoPopUp);
	}

	public void waitForPleaseEnterRegistrationNoPopUp() {
		utils.waitForVisibility(pleaseEnterRegistraionNoPopUp, 1);
	}

	// Type Of Check Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select type of check']")
	private WebElement pleaseSelectTypeOfCheckPopUp;

	// Mthods
	public boolean isPleaseSelectTypeOfCheckPopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectTypeOfCheckPopUp, 1);
	}

	public String getPleaseSelectTypeOfCheckPopUpText() {
		return utils.getElementText(pleaseSelectTypeOfCheckPopUp);
	}

	public void waitForPleaseSelectTypeOfCheckPopUp() {
		utils.waitForVisibility(pleaseSelectTypeOfCheckPopUp, 1);
	}

	// Type Of Approach Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select type of approach']")
	private WebElement pleaseSelectTypeOfApproachPopUp;

	// Methods
	public boolean isPleaseSelectTypeOfApproachPopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectTypeOfApproachPopUp, 1);
	}

	public String getPleaseSelectTypeOfApproachPopUpText() {
		return utils.getElementText(pleaseSelectTypeOfApproachPopUp);
	}

	public void waitForPleaseSelectTypeOfApproachPopUp() {
		utils.waitForVisibility(pleaseSelectTypeOfApproachPopUp, 1);
	}

	// From Airport Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select from airport']")
	private WebElement pleaseSelectFromAirportPopUp;

	// Methods
	public boolean isPleaseSelectFromAirportPopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectFromAirportPopUp, 1);
	}

	public String getPleaseSelectFromAirportPopUpText() {
		return utils.getElementText(pleaseSelectFromAirportPopUp);
	}

	public void waitForPleaseSelectFromAirportPopUp() {
		utils.waitForVisibility(pleaseSelectFromAirportPopUp, 1);
	}

	// To Airport Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select to airport']")
	private WebElement pleaseSelectToAirportPopUp;

	// Methods
	public boolean isPleaseSelectToAirportPopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectToAirportPopUp, 5);
	}

	public String getPleaseSelectToAirportPopUpText() {
		return utils.getElementText(pleaseSelectToAirportPopUp);
	}

	public void waitForPleaseSelectToAirportPopUp() {
		utils.waitForVisibility(pleaseSelectToAirportPopUp, 5);
	}

	// day/Night for Take Off Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please select day/night for take off time')]")
	private WebElement pleaseSelectday_nightForTakeOffTimePopUp;

	// Methods
	public boolean isPleaseSelectDayNightForTakeOffTimePopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectday_nightForTakeOffTimePopUp, 5);
	}

	public String getPleaseSelectDayNightForTakeOffTimePopUpText() {
		return utils.getElementText(pleaseSelectday_nightForTakeOffTimePopUp);
	}

	public void waitForPleaseSelectDayNightForTakeOffTimePopUp() {
		utils.waitForVisibility(pleaseSelectday_nightForTakeOffTimePopUp, 5);
	}

	// day/Night for Landing Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please select day/night for landing time')]")
	private WebElement pleaseSelectday_nightForLandingTimePopUp;

	// Methods
	public boolean isPleaseSelectDayNightForLandingTimePopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectday_nightForLandingTimePopUp, 5);
	}

	public String getPleaseSelectDayNightForLandingTimePopUpText() {
		return utils.getElementText(pleaseSelectday_nightForLandingTimePopUp);
	}

	public void waitForPleaseSelectDayNightForLandingTimePopUp() {
		utils.waitForVisibility(pleaseSelectday_nightForLandingTimePopUp, 5);
	}

	// Select Seat Occupied Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please select seat occupied')]")
	private WebElement pleaseSelectSeatOccupiedPopUp;

	// Methods
	public boolean isPleaseSelectSeatOccupiedPopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectSeatOccupiedPopUp, 5);
	}

	public String getPleaseSelectSeatOccupiedPopUpText() {
		return utils.getElementText(pleaseSelectSeatOccupiedPopUp);
	}

	public void waitForPleaseSelectSeatOccupiedPopUp() {
		utils.waitForVisibility(pleaseSelectSeatOccupiedPopUp, 5);
	}

	// Select Aeroplane Type Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please select aeroplane type')]")
	private WebElement pleaseSelectAeroplaneTypePopUp;

	// Methods
	public boolean isPleaseSelectAeroplaneTypePopUpDisplayed() {
		return utils.isElementDisplayed(pleaseSelectAeroplaneTypePopUp, 5);
	}

	public String getPleaseSelectAeroplaneTypePopUpText() {
		return utils.getElementText(pleaseSelectAeroplaneTypePopUp);
	}

	public void waitForPleaseSelectAeroplaneTypePopUp() {
		utils.waitForVisibility(pleaseSelectAeroplaneTypePopUp, 5);
	}

}