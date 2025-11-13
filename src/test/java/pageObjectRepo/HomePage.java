package pageObjectRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;

/**
 * Page Object for the Home page.
 * Keeps all locators and method names as provided.
 */
public class HomePage {
    // ====== DRIVER SETUP ======
    private final AppiumDriver driver;

    // ====== LOCATORS ======
    @FindBy(id = "home_page_unique_element_id") // TODO: Update with the actual accessibility ID or locator for home
    private WebElement homePageIdentifier;

    // ====== CONSTRUCTOR ======
    /**
     * Initializes PageFactory elements.
     * @param driver AppiumDriver instance from MobileDriverManager.
     */
    public HomePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ====== UI ACTIONS / VALIDATORS ======

    /**
     * Checks if the unique element identifying Home page is displayed.
     * @return true if home page element is visible; false otherwise
     */
    public boolean isHomeDisplayed() {
        try {
            return homePageIdentifier.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
