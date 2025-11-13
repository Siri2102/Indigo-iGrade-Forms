package flows;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectRepo.CalenderPage;


public class GradingFlow extends BaseClass {

    /**
     * Flow: Open hamburger menu, click on Grading & Assessment.
     * Avoid Thread.sleep; use waits if possible.
     */
    @Test(groups = "calendar")
    public void clickOnGradingAssesementUnderHumburgerButton() {
        CalenderPage calender = new CalenderPage(driver);
        calender.tapHamburgerMenu();
        calender.tapGradingAndAssessment();

        // TODO: Replace Thread.sleep with an explicit wait if possible
        // Example:
        // utils.waitForElement(expectedElementOnNextScreen);
        // For now, keeping sleep as you wrote:
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
