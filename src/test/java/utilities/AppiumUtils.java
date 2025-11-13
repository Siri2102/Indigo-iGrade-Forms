package utilities;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;

public class AppiumUtils {

	private final AppiumDriver driver;
	private static final int DEFAULT_WAIT = 15;
	private static final int SCROLL_MAX_ATTEMPTS = 8;

	public AppiumUtils(AppiumDriver driver) {
		this.driver = driver;
	}

	/**
	 * Selects a value from an iOS Picker Wheel.
	 * 
	 * @param fieldLocator Locator for the element that opens the picker
	 * @param value        The exact value to set in the picker wheel
	 */
	public void selectIOSPickerWheelValue(WebElement fieldLocator, String value) {
		try {
			// Step 1: Open the picker by tapping the field
			click(fieldLocator);

			// Step 2: Locate the picker wheel
			WebElement pickerWheel = waitForElement(By.className("XCUIElementTypePickerWheel"), DEFAULT_WAIT);

			// Step 3: Set the value directly
			pickerWheel.clear();
			pickerWheel.sendKeys(value);

			// Optional Step 4: Tap 'Done' if available to confirm
			try {
				WebElement doneButton = driver.findElement(By.xpath("//XCUIElementTypeButton[@label='Done']"));
				doneButton.click();
			} catch (NoSuchElementException e) {
				// If there's no Done button, ignore
			}

			System.out.println("✅ Picker wheel value set to: " + value);
		} catch (Exception e) {
			System.err.println("❌ Failed to select picker wheel value: " + e.getMessage());
			throw e;
		}
	}

	// ===== Sign Gesture =====
	public void performSignatureGesture(WebElement signatureField, int[][] points) {
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence sequence = new Sequence(finger, 1);

		sequence.addAction(
				finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), points[0][0], points[0][1]));
		sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

		for (int i = 1; i < points.length; i++) {
			sequence.addAction(finger.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(),
					points[i][0], points[i][1]));
		}
		sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(sequence));
	}

	// ===== Basic Waits =====

	public WebElement waitForElement(By locator) {
		return waitForElement(locator, DEFAULT_WAIT);
	}

	public WebElement waitForElement(By locator, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public WebElement waitForElement(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// ===== Click/Send Keys Utilities =====

	public void click(By locator) {
		waitForElement(locator).click();
	}

	public void click(WebElement element) {
		waitForElement(element).click();
	}

	public String getAttribute(WebElement element, String attributeName) {
		if (element == null || attributeName == null || attributeName.isEmpty()) {
			throw new IllegalArgumentException("Element and attribute name must not be null or empty");
		}
		try {
			return element.getAttribute(attributeName);
		} catch (Exception e) {
			// Optionally you can log this exception or handle it depending on your logging
			// framework
			return null;
		}
	}

	public void sendKeys(By locator, String text) {
		WebElement el = waitForElement(locator);
		el.clear();
		el.sendKeys(text);
	}

	public void sendKeys(WebElement element, String text) {
		WebElement el = waitForElement(element);
		el.clear();
		el.sendKeys(text);
	}

	// ===== Text/Attribute Utilities =====

	public String getElementText(By locator) {
		return waitForElement(locator).getText();
	}

	public String getElementText(WebElement element) {
		return waitForElement(element).getText();
	}

	// ===== Displayed Checks =====

	public boolean isElementDisplayed(By locator, int timeoutInSeconds) {
		try {
			waitForElement(locator, timeoutInSeconds);
			return true;
		} catch (TimeoutException | NoSuchElementException e) {
			return false;
		}
	}

	public boolean isElementDisplayed(WebElement element, int timeoutInSeconds) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
					.until(ExpectedConditions.visibilityOf(element));
			return element.isDisplayed();
		} catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
			return false;
		}
	}

	// ===== Scrolls =====

	public void scrollToText(String text) {
		Map<String, Object> scrollObject = new HashMap<>();
		scrollObject.put("direction", "down");
		scrollObject.put("predicateString", "label == '" + text + "'");
		try {
			driver.executeScript("mobile: scroll", scrollObject);
		} catch (Exception e) {
			System.err.println("Unable to scroll to text: " + text);
		}
	}

	public void scrollDownToElementByText(String visibleText) {
		// Use starts-with to match elements whose name begins with visibleText,
		// ignoring trailing chars
		By locator = By.xpath("//*[starts-with(@name, '" + visibleText + "')]");

		for (int i = 0; i < SCROLL_MAX_ATTEMPTS; i++) {
			if (isElementDisplayed(locator, 1)) {
				return;
			}
			scrollToText(visibleText);
			try {
				Thread.sleep(200);
			} catch (InterruptedException ignored) {
			}
		}
		System.err.println("Element with text starting with '" + visibleText + "' not found after scrolling.");
	}

	public void scrollUpToElementByText(String visibleText) {
		Map<String, Object> scrollObject = new HashMap<>();
		scrollObject.put("predicateString", "label == '" + visibleText + "'");
		scrollObject.put("direction", "up");
		try {
			driver.executeScript("mobile: scroll", scrollObject);
		} catch (Exception e) {
			System.err.println("Failed to scroll up to: " + visibleText);
		}
	}

	public void scrollUp(int amountToSwipe) {
		performSwipe(200, 600, 200, amountToSwipe);
	}

	public void scrollDown(int amountToSwipe) {
		performSwipe(200, 200, 200, amountToSwipe);
	}

	private void performSwipe(int startX, int startY, int endX, int endY) {
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), startX, startY));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), Origin.viewport(), endX, endY));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Collections.singletonList(swipe));
	}

	public void scrollToElementIOS(String elementLabel) {
		Map<String, Object> scrollObject = new HashMap<>();
		scrollObject.put("direction", "down");
		scrollObject.put("predicateString", "label == '" + elementLabel + "'");
		scrollObject.put("toVisible", true);
		((IOSDriver) driver).executeScript("mobile: scroll", scrollObject);
	}

	// ===== Tap Actions =====

	public void tapOnElementUsingCenterCordinate(By locator) {
		WebElement element = waitForElement(locator);
		tapOnElementUsingCenterCordinate(element);
	}

	public WebElement waitForVisibility(WebElement element, int timeoutInSeconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
			return wait.until(ExpectedConditions.visibilityOf(element));
		} catch (TimeoutException e) {
			System.out.println("Element not visible: " + element);
			return null;
		}
	}

	public void tapOnElementUsingCenterCordinate(WebElement element) {
		element = waitForElement(element);
		Point location = element.getLocation();
		int centerX = location.getX() + (element.getSize().getWidth() / 2);
		int centerY = location.getY() + (element.getSize().getHeight() / 2);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);

		tap.addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), centerX, centerY));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		((RemoteWebDriver) driver).perform(Collections.singletonList(tap));
	}

	// Clicking on the segements for PRO, COM ,etc
	public void clickOnSegment(AppiumDriver driver, WebElement element, int segmentIndex, int totalSegments) {
		if (segmentIndex < 1 || segmentIndex > totalSegments) {
			throw new IllegalArgumentException(
					"Segment index must be between 1 and " + totalSegments + ". Got: " + segmentIndex);
		}

		Point location = element.getLocation();
		Dimension size = element.getSize();

		int startX = location.getX();
		int startY = location.getY();
		int width = size.getWidth();
		int height = size.getHeight();

		// Calculate segment width dynamically according to totalSegments
		int segmentWidth = width / totalSegments;

		// Tap X is center of the target segment
		int tapX = startX + segmentWidth * (segmentIndex - 1) + segmentWidth / 2;
		int tapY = startY + height / 2;

		System.out.println("Tapping segment " + segmentIndex + "/" + totalSegments + " at coordinates (" + tapX + ", "
				+ tapY + ")");

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Collections.singletonList(tap));
	}

	// ===== Dynamic Element Tap with Scroll =====

	public boolean findAndTapDynamicElementWithScroll(String dynamicXpath, String anchorText, int maxScrolls) {
		for (int i = 0; i < maxScrolls; i++) {
			try {
				WebElement target = driver.findElement(By.xpath(dynamicXpath));
				if (target.isDisplayed() && target.isEnabled()) {
					tapOnElementUsingCenterCordinate(target);
					System.out.println("Clicked element after scroll #" + (i + 1));
					return true;
				}
			} catch (NoSuchElementException | ElementNotInteractableException e) {
				System.out.println("Element not found, scrolling attempt #" + (i + 1));
				scrollToText(anchorText);
				try {
					Thread.sleep(200);
				} catch (InterruptedException ignored) {
				}
			}
		}
		System.err.println("Failed to find/click element after " + maxScrolls + " scrolls: " + dynamicXpath);
		return false;
	}

	// ======= NEW ADVANCED UTILS (Add these!) =======

	/** Wait until element is clickable (visible & enabled) */
	public WebElement waitForElementToBeClickable(By locator, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public WebElement waitForElementToBeClickable(WebElement element, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(ExpectedConditions.elementToBeClickable(element));
	}

	/** Wait until text is present in element */
	public boolean waitForTextToBePresent(By locator, String text, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
	}

	/** Wait for an attribute to have a certain value */
	public boolean waitForAttributeToBe(By locator, String attribute, String value, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(ExpectedConditions.attributeToBe(locator, attribute, value));
	}

	/** Wait for element to be invisible */
	public boolean waitForElementInvisible(By locator, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public void clickCloseIcon(AppiumDriver driver, WebElement container) {
		// Get container location + size
		int startX = container.getLocation().getX();
		int startY = container.getLocation().getY();
		int width = container.getSize().getWidth();
		int height = container.getSize().getHeight();

		// Approx position of ❌ → right side, vertically centered
		int clickX = startX + width - 15; // adjust padding if needed
		int clickY = startY + (height / 2);

		// Tap using W3C actions
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), clickX, clickY));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		((RemoteWebDriver) driver).perform(Arrays.asList(tap));
	}

}
