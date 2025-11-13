package testScript;

import org.testng.annotations.Test;

import flows.GradingFlow;
import pageObjectRepo.GradingPage;
import pageObjectRepo.OffilineData;
import pageObjectRepo.PendingGradingPage;
import pageObjectRepoPBS.GradingCompletePage;
import pageObjectRepoPBS.GradingGeneralInfoPage;
import pageObjectRepoPBS.OverallOutComePage;
import pageObjectRepoPBS.TraineesPage;

public class PBSFormTest extends GradingFlow {
	@Test
	public void test() throws InterruptedException {
		TraineesPage traineesPage = new TraineesPage(driver);
		GradingPage gradingPage = new GradingPage(driver);
		GradingGeneralInfoPage gradingGeneralInfoPage = new GradingGeneralInfoPage(driver);
		OverallOutComePage overallOutComePage = new OverallOutComePage(driver);
		GradingCompletePage gradingCompletePage = new GradingCompletePage(driver);
		PendingGradingPage pendingGradingPage = new PendingGradingPage(driver);
		OffilineData offilineData = new OffilineData(driver);
		traineesPage.getTabTextsAfterAssertingVisibility();
		traineesPage.assertScheduleHeadersVisibleAndGetText();
		traineesPage.clickGradeButton();
		gradingGeneralInfoPage.assertSimulatorBookingStaticFields();
		gradingPage.clickOnHomeIcon();
		offilineData.assertOfflineDataVisibleAndGetText();
		offilineData.clickOnOfflineData();
		gradingGeneralInfoPage.assertSimulatorBookingStaticFields();
		gradingGeneralInfoPage.setRegistrationNo("TEST USER");
		gradingGeneralInfoPage.clickLoftPanel();
		gradingGeneralInfoPage.selectGradeForRowsSequentially("COM", 2, "");
		gradingGeneralInfoPage.scrollToAndClickMbtPanel();
		gradingGeneralInfoPage.selectGradeForRowsSequentially("PRO", 3, "");
		gradingGeneralInfoPage.scrollToAndClickSbtPanel();
		gradingGeneralInfoPage.selectGradeForRowsSequentially("FPA", 4, "SBT");
		gradingGeneralInfoPage.clickSaveAndNextButton();
		overallOutComePage.qualificationText();
		overallOutComePage.assertOverallAssessmentElementsVisibleForBoth();
		overallOutComePage.selectLvtoNo(0);
		overallOutComePage.selectLvtoYes(1);
		overallOutComePage.selectCatIIYes(0);
		overallOutComePage.selectCatIIYes(1);
		overallOutComePage.tapCatIIApproachCount(0, 1);
		overallOutComePage.tapCatIIApproachCount(1, 0);
		overallOutComePage.enterRemarks(0, "adding remarks for the first user");
		overallOutComePage.enterRemarks(1, "adding remarks for the second user");
		overallOutComePage.openQualificationDropdown();
		Thread.sleep(5000);
		// (//XCUIElementTypeOther[contains(@name,'96 A non-serializable value was
		// detected in the state, in the path')])[last()]
		overallOutComePage.clickSaveAndNextButton();
		overallOutComePage.isHeaderOfDelayPopUpVisible();
		overallOutComePage.enterCommentForDelay("adding delay comment");
		overallOutComePage.tapSubmitCommentForDelayPopUp();
		overallOutComePage.isPreviewHeaderVisible();
		overallOutComePage.tapNextPreview();
		overallOutComePage.isInstructorAcknowledgementHeaderVisible();
		overallOutComePage.tapSubmitInstructorAcknowledgement();
		overallOutComePage.isInstructorAcknowledgementHeaderVisible();
		overallOutComePage.tapSubmitInstructorAcknowledgement();
		gradingCompletePage.isPleaseSignBelowHeaderVisible();
		gradingCompletePage.signOnSignatureTextField();
		gradingCompletePage.tapSaveForPleaseSignBelow();
		gradingCompletePage.tapCompleteGradingButton();
		gradingCompletePage.clickOkButton();
		traineesPage.assertScheduleHeadersVisibleAndGetText();
		gradingPage.clickPendingGradingTab();
		pendingGradingPage.assertScheduleHeadersVisibleAndGetText();
		pendingGradingPage.tapFeedbackButton();
		if (pendingGradingPage.tapFeedbackButton() == true) {
			pendingGradingPage.isFeedbackPopupVisible();
			pendingGradingPage.tapFeedbackSubmit();
			pendingGradingPage.isFeedbackRequiredAlertVisible();
			pendingGradingPage.clickFeedbackRequiredAlertOk();
			pendingGradingPage.enterFeedbackText("giving feedback");
			pendingGradingPage.tapFeedbackSubmit();
		}
	}
}
