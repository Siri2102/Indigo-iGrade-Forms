package base;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;
    private static final Map<Long, ExtentTest> extentTestMap = new ConcurrentHashMap<>();

    public synchronized static ExtentReports getReporter() {
        if (extent == null) {
            // Use a timestamp for report file to avoid overwriting
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportName = "Test-Report-" + timeStamp + ".html";
            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport/" + reportName;
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportPath);

            htmlReporter.config().setDocumentTitle("Automation Test Report");
            htmlReporter.config().setReportName("Functional Test Report");
            htmlReporter.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            // No hardcoded system info here—set from @BeforeSuite
        }
        return extent;
    }

    public static ExtentTest getTest() {
        return extentTestMap.get(Thread.currentThread().getId());
    }

    public static ExtentTest startTest(String testName, String desc) {
        ExtentTest test = getReporter().createTest(testName, desc);
        extentTestMap.put(Thread.currentThread().getId(), test);
        return test;
    }

    // Remove flush from here—flush only at suite end!
    public static void endTest() {
        // No-op: keep for interface compatibility
    }

    public static void removeTest() {
        extentTestMap.remove(Thread.currentThread().getId());
    }
}
