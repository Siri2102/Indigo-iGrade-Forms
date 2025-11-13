package base;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;
import pageObjectRepo.LoginPage;
import utilities.TestDataClass;

public class BaseClass {

    protected AppiumDriver driver;
    protected LoginPage login;
    protected ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        ExtentReports extent = ExtentManager.getReporter();
        extent.setSystemInfo("App", TestDataClass.getProperty("app"));
        extent.setSystemInfo("Environment", TestDataClass.getProperty("environment"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
    }

    @BeforeTest
    public void setUp() throws Exception {
        System.out.println("=== [DEBUG] Entering BaseClass.setUp() ===");
        try {
            driver = MobileDriverManager.getInstance();
            System.out.println("=== [DEBUG] Driver after getInstance: " + driver);

            // ---------- LOGIN FLOW ----------
            login = new LoginPage(driver);

            // Use Thread.sleep only for demo; replace with explicit waits for production
            login.clickHereToLogin();
            login.enterUsername(TestDataClass.getProperty("username")); // Username from TestData.properties
            login.enterPassword(TestDataClass.getProperty("password")); // Password from TestData.properties
            Thread.sleep(500);
            login.clickLoginButton();
            System.out.println("=== [DEBUG] Login complete, ready for tests ===");
            // --------------------------------
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("=== [DEBUG] Exception in setUp(): " + e.getMessage());
            throw e;
        }
    }

    @BeforeMethod
    public void beforeMethod(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testDesc = result.getMethod().getDescription();
        test = ExtentManager.startTest(testName, testDesc != null ? testDesc : "");

        for (String group : result.getMethod().getGroups()) {
            test.assignCategory(group);
        }
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                test.log(Status.FAIL, "Test Case Failed: " + result.getName());
                test.log(Status.FAIL, result.getThrowable());

                String screenshotPath = captureScreenshot(result.getName());
                if (!screenshotPath.isEmpty()) {
                    test.fail("Screenshot attached:").addScreenCaptureFromPath(screenshotPath);
                }
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.log(Status.SKIP, "Test Case Skipped: " + result.getName());
            } else {
                test.log(Status.PASS, "Test Case Passed: " + result.getName());
            }
        } catch (Exception e) {
            test.warning("Exception in @AfterMethod: " + e.getMessage());
        } finally {
            ExtentManager.endTest();
            ExtentManager.removeTest();
        }
    }

    @AfterTest
    public void tearDown() {
        try {
            if (driver != null) {
                MobileDriverManager.quitDriver();
                driver = null;
            }
        } catch (Exception e) {
            System.err.println("Error while quitting driver: " + e.getMessage());
        }
    }

    @AfterSuite
    public void afterSuite() {
        ExtentManager.getReporter().flush();
    }

    /**
     * Captures screenshot and returns the absolute file path for reporting.
     * Null-checks the driver to avoid NPEs.
     */
    protected String captureScreenshot(String screenshotName) {
        try {
            if (driver == null) {
                System.err.println("Driver is null, cannot capture screenshot.");
                return "";
            }
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);

            String directoryPath = Paths.get(System.getProperty("user.dir"), "test-output", "ExtentReport", "screenshots").toString();
            Files.createDirectories(Paths.get(directoryPath));

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = screenshotName + "_" + timestamp + ".png";
            Path filePath = Paths.get(directoryPath, fileName);

            Files.copy(srcFile.toPath(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return filePath.toString();
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return "";
        }
    }

    // Reporting utility methods
    protected void logInfo(String message) {
        if (test != null) test.log(Status.INFO, message);
    }
    protected void logPass(String message) {
        if (test != null) test.log(Status.PASS, message);
    }
    protected void logFail(String message) {
        if (test != null) test.log(Status.FAIL, message);
    }
    protected void logWarning(String message) {
        if (test != null) test.log(Status.WARNING, message);
    }
}
