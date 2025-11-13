package base;

import java.net.URL;
import java.time.Duration;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import utilities.AppiumConfigReader;

public class MobileDriverManager {

    private static AppiumDriver driver = null;

    private MobileDriverManager() {}

    public static AppiumDriver getInstance() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    private static AppiumDriver createDriver() {
        try {
            String platformName    = AppiumConfigReader.get("platformName");
            String automationName  = AppiumConfigReader.get("automationName");
            String deviceName      = AppiumConfigReader.get("deviceName");
            String platformVersion = AppiumConfigReader.get("platformVersion");
            String udid            = AppiumConfigReader.get("udid");
            String bundleId        = AppiumConfigReader.get("bundleId");

            String appiumServerURL = AppiumConfigReader.get("appiumServerURL");
            if (appiumServerURL == null || appiumServerURL.trim().isEmpty()) {
                appiumServerURL = "http://127.0.0.1:4723/";
            }

            // Print all loaded config values
            System.out.println("=== Loaded Appium Capabilities ===");
            System.out.println("platformName:    " + platformName);
            System.out.println("automationName:  " + automationName);
            System.out.println("deviceName:      " + deviceName);
            System.out.println("platformVersion: " + platformVersion);
            System.out.println("udid:            " + udid);
            System.out.println("bundleId:        " + bundleId);
            System.out.println("appiumServerURL: " + appiumServerURL);

            // Validate all required capabilities
            if (platformName == null || automationName == null || deviceName == null ||
                platformVersion == null || udid == null || bundleId == null) {
                throw new RuntimeException("One or more required Appium capabilities are missing from appium.properties!");
            }

            XCUITestOptions options = new XCUITestOptions()
                .setPlatformName(platformName)
                .setAutomationName(automationName)
                .setDeviceName(deviceName)
                .setPlatformVersion(platformVersion)
                .setUdid(udid)
                .setBundleId(bundleId)
                .autoAcceptAlerts()
                .setWdaLaunchTimeout(Duration.ofSeconds(20));


            return new IOSDriver(new URL(appiumServerURL), options);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize Appium driver: " + e.getMessage(), e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Error quitting Appium driver: " + e.getMessage());
            } finally {
                driver = null;
            }
        }
    }
}
