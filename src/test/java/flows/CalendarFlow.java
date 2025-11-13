package flows;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectRepo.CalenderPage;

public class CalendarFlow extends BaseClass {

    /**
     * Flow: From Year view, open first event, proceed to grading.
     * (You can add more asserts or logs as needed)
     */
    @Test(groups = "calendar")
    public void clickOnGradingAssesementUnderHumburgerButton() {
        CalenderPage calender = new CalenderPage(driver);
        calender.tapYearButton();
        calender.tapFirstEventDay();
        calender.tapProceedToGradingButton();

        // Optional: Log/reporting
        // logInfo("Completed grading assessment flow from Calendar page.");
    }
}
