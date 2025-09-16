package Utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static final ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>();
    private static ExtentReports extent;

    private static final String homeFolder = System.getProperty("user.dir");
    private static String reportFilePath;

    // 💡 These are now static so the same timestamp is reused throughout
    private static final Date startTime = new Date();
    private static final String dateFolder = new SimpleDateFormat("yyyy-MM-dd").format(startTime);
    private static final String fileTimestamp = new SimpleDateFormat("yyyy-MM-dd--HH-mm-ss").format(startTime);

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String reportDir = homeFolder + "\\src\\test\\resources\\Reports\\ExtentReports" + "\\" + dateFolder;
            new File(reportDir).mkdirs(); // Ensure the folder exists

            reportFilePath = reportDir + "\\" + fileTimestamp + ".html";

            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportFilePath);
            htmlReporter.config().setDocumentTitle("Test Results");
            htmlReporter.config().setReportName("Automation Report");
            htmlReporter.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            
            // System and environment info
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("OS Version", System.getProperty("os.version"));
            extent.setSystemInfo("Architecture", System.getProperty("os.arch"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("User Language", System.getProperty("user.language"));
            extent.setSystemInfo("Timezone", System.getProperty("user.timezone"));
            extent.setSystemInfo("Working Directory", System.getProperty("user.dir"));
            extent.setSystemInfo("Execution Date", java.time.LocalDate.now().toString());
            extent.setSystemInfo("Execution Time", java.time.LocalTime.now().toString());

            // Custom or static test info
            extent.setSystemInfo("Tester", "Kamlesh Gupta");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome"); // or parameterized
            extent.setSystemInfo("Application", "HDFC Life Web App");
        }
        return extent;
    }

    public static synchronized ExtentTest getTest() {
        return extentTestThreadLocal.get();
    }

    public static synchronized void setTest(ExtentTest test) {
        extentTestThreadLocal.set(test);
    }

    public static synchronized void removeTest() {
        extentTestThreadLocal.remove();
    }

    public static String getReportFilePath() {
        return reportFilePath;
    }
}
