package tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Utilities.CommonMethods;
import Utilities.EmailReportSender;
import Utilities.ExtentManager;
import io.github.bonigarcia.wdm.WebDriverManager;

class goibibo {



	WebDriver driver;
	CommonMethods cm;
	private ExtentTest test;
	WebDriverWait wait;
	ChromeOptions options;

	private String excelName = "Goibibo"; // without .xlsx
	private String excelSheetName = "Testcase1";
	private String path;
	private String methodName;
	private String className = (new Exception().getStackTrace()[0].getClassName()).replace("tests.", "");
	private int i = 1;
	private int rowNum;
	static String homeFolder = System.getProperty("user.dir");
	private static Instant t1;
	private static Instant t2;
	private static String downloadPath;
	private String comments;
	private boolean issue;
	  

	private String input(String input) throws IOException, InterruptedException {
		return cm.getDataUsingColumnName("Details", input);
	}

	@BeforeClass
	private void setup() throws Exception {
		// Define download path
		downloadPath = System.getProperty("user.dir") + "/src/test/resources/downloads/";
		File downloadDir = new File(downloadPath);
		if (!downloadDir.exists())
			downloadDir.mkdirs();

		// Setup WebDriverManager and ChromeOptions
		WebDriverManager.chromedriver().setup();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadPath.replace("/", "\\"));
		prefs.put("download.prompt_for_download", false);
		prefs.put("download.directory_upgrade", true);
		prefs.put("safebrowsing.enabled", true);
		 // ✅ 2. Remove "Chrome is being controlled..." message
		prefs.put("excludeSwitches", new String[]{"enable-automation"});
		prefs.put("useAutomationExtension", false);
		prefs.put("profile.default_content_setting_values.notifications", 2); // 1: Allow, 2: Block

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
//		options.addArguments("--incognito");
//		 // ✅ 3. Optional: Set user-agent to avoid detection
//        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) " +
//                "AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36");
		options.addArguments("--disable-blink-features=AutomationControlled");

		
		// Launch browser
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();

		// Initialize wait
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		// Initialize CommonMethods, Excel Path, and Reporting
		cm = new CommonMethods(driver, excelName, excelSheetName);
		path = cm.excelOutput(this.getClass().getSimpleName());
//		System.out.println("Excel Output Path: " + path);
		
		test = ExtentManager.getInstance().createTest(this.getClass().getSimpleName());
		ExtentManager.setTest(test);
		test.log(Status.INFO, "Started executing class → " + className);
		
		System.out.println("[INFO] Setup completed and browser launched.\n");
		
		// Navigate to URL from Excel > Details Sheet
		driver.get(input("URL"));
		test.log(Status.INFO,"Navigated to URL:" + input("URL"));
		System.out.println("[INFO] Navigated to URL: "+ input("URL")+"\n");
				
		// Start execution timer
		t1 = Instant.now();
				
		test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	}

	
	@Test(dataProvider = "search", dataProviderClass = CommonMethods.class)// retryAnalyzer = Utilities.Retry.class)
	public void executeTestcases(String TripType, String FromCity, String ToCity, String DepartureDate,
	                             String ReturnDate, String SpecialFares, String MobileNumber) throws Exception {

				
	    methodName = new Exception().getStackTrace()[0].getMethodName();
	    test.log(Status.INFO, "<br>✅ <b>Starting Test Case: " + methodName + "</b><br>TestCase ➤ " + i);

	    rowNum = i;
	    System.out.println("\nTestCase ---> " + i);
	    comments = "";
	    issue=false;
		
	  
	        int step = 1;
	        
	        if(i==1) {
		        cm.safeClick(By.xpath("//span[contains(@class,'logSprite icClose')]"));
		        test.log(Status.INFO, step++ + ". Clicked on Close Button for SignIn/ SignUp Popup");
	        	
		        cm.safeClick(By.xpath("//div[@data-id='dweb_pip_id']//p"));
		        test.log(Status.INFO, step++ + ". Clicked on Closed Ads Popup Located at Left Bottom");
		        
		     
		        cm.safeClick(By.xpath("//p[contains(text(),'"+TripType+"')]"));
		        test.log(Status.INFO, step++ + ". Clicked on Type of Trip");
	        }else {
	        	driver.get(input("URL"));
	        	cm.doubleClick(By.xpath("//p[contains(text(),'"+TripType+"')]"));
	 	        test.log(Status.INFO, step++ + ". Clicked on Type of Trip");
	        }
	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	        i++;
	        
	        cm.safeClick(By.xpath("//span[contains(text(),'From')]//following-sibling::p"));
	        cm.typeAndWait(By.xpath("//span[contains(text(),'From')]//following-sibling::input"), FromCity);
	        cm.safeClick(By.xpath("//span[contains(text(),'"+FromCity+"')]"));
	        test.log(Status.INFO, step++ + ". Entered Travelling From City: **" + FromCity + "**");
	        
	        Thread.sleep(1000);
//	        cm.safeClick(By.xpath("//span[contains(text(),'To')]//following-sibling::p"));
	        cm.typeAndWait(By.xpath("//span[contains(text(),'To')]//following-sibling::input"), ToCity);
	        cm.safeClick(By.xpath("//span[contains(text(),'"+ToCity+"')]"));
	        test.log(Status.INFO, step++ + ". Entered Travelling To City: **" + ToCity + "**");
	        
//	        System.out.println(TripType);
	        if(TripType.equalsIgnoreCase("One-way")) {
	            cm.validateAndSelectDates(DepartureDate, null);
	            test.log(Status.INFO, step++ + ". Departure Date SelecteD as: **" + DepartureDate );
	        }else if(TripType.equalsIgnoreCase("Round-trip")) {
	            cm.validateAndSelectDates(DepartureDate, ReturnDate);
	            test.log(Status.INFO, step++ + ". Departure Date SelecteD as: **" + DepartureDate + "**<br> Return Date Selected as: **"+ReturnDate+"**");
	        }

	        if(SpecialFares!=null || !SpecialFares.isBlank() || !SpecialFares.isEmpty() || !SpecialFares.equalsIgnoreCase("Regular") ) {
		        cm.safeClick(By.xpath("//div[contains(text(),'"+SpecialFares+"')]"));
		        test.log(Status.INFO, step++ + ". Selected Special Fare Checkbox for: "+SpecialFares);
	        }
	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	        
	        cm.safeClick(By.xpath("//span[contains(text(),'SEARCH FLIGHTS')]"));
	        test.log(Status.INFO, step++ + ". Clicked on SEARCH FLIGHTS Button");
	        Thread.sleep(2000); 

	        //cm.clickIfVisible(By.xpath("//button[contains(text(),'GOT IT')]"));
	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	        
	        try {
	            cm.waitForElementToBeVisible(By.xpath("//*[contains(text(),'GOT IT')]"), 7);

	            if (SpecialFares.equalsIgnoreCase("Student")) {
	                cm.waitAndClick("//*[contains(text(),'GOT IT')]");
	                test.log(Status.INFO, step++ + ". Clicked to Close 'Okay, Got It!' Popup");
	            } else {
	                cm.JavascriptScroll(100);
	                cm.safeClick(By.xpath("//*[contains(text(),'GOT IT')]"));
	                test.log(Status.INFO, step++ + ". Clicked to Close Got It Popup");
	            }

	        } catch (TimeoutException | NoSuchElementException e1) {
	            try {
	                cm.waitForPresenceOfElement(By.xpath("//span[contains(text(),'Flights from')]"), 2);
	            } catch (Exception e2) {
	                cm.waitForElementToBeVisible(By.xpath("//p[contains(text(),'Flights Not Found')]"));
	                comments = "Flights Not Found";
	                issue = true;
	                test.log(Status.INFO, step++ + ". Flights Not Found, Hence Terminated This Testcase");
	                System.out.println(comments+", hence terminated this testcase");
	            }

	        } catch (Exception e) {
	            test.log(Status.FAIL, step++ + ". Unexpected error while handling 'Got It' popup: " + e.getMessage());
	        }

	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	        
	        if(issue==false) {
		        if(TripType.equalsIgnoreCase("One-way")) {
		        	  //"((//p[contains(text(),'"+FlightName+"')]/ancestor::div)[26]/parent::div)/following-sibling::div//span[contains(text(),'Lock this price')]"
			        cm.JavascriptScroll(By.xpath("(//span[contains(text(),'Lock this price')])[1]"));
				    cm.safeClick(By.xpath("(//span[contains(text(),'Lock this price')])[1]"));
				    test.log(Status.INFO, step++ + ". Clicked on 'Lock this price' for flight");
		        }else {
		        	 cm.safeClick(By.xpath("//button[contains(text(),'Book Now')]"));
					 test.log(Status.INFO, step++ + ". Clicked on 'Book Now' Button");
					    
					 cm.safeClick(By.xpath("//button[contains(text(),'LOCK NOW')]"));
					 test.log(Status.INFO, step++ + ". Clicked on 'CONTINUE' Button");
		        }
		        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
		        
		        cm.typeAndWait(By.xpath("//input[contains(@name,'phone')]"), MobileNumber);
		        test.log(Status.INFO, step++ + ". Entered Mobile Number to Login: **" + MobileNumber + "**");
		        
		        cm.waitForElementToBeVisible(By.xpath("//h3[contains(text(),'Verify OTP')]"));
		        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	        }
	   
	}

	

@AfterMethod
public void AfterMethod(ITestResult result) throws IOException, InterruptedException {
    
	Map<String, String> calculatedQuotes = new HashMap<>();
	calculatedQuotes.put("View/Comments", comments);
	    
    try {
        
        if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("[INFO] Test Case Passed: " + methodName);
            test.log(Status.PASS, "🎉 Test Case Passed: " + methodName);
            calculatedQuotes.put("Status", "Pass");
            cm.setStatus(path, rowNum, calculatedQuotes);
        } else if (result.getStatus() == ITestResult.FAILURE) {
            String errorMessage = (result.getThrowable() != null) ? result.getThrowable().getMessage() : "Unknown Error";
            String reason = errorMessage.contains("Build info:") ? errorMessage.split("Build info:")[0] : errorMessage;
            System.out.println("[ERROR] Test Failed: " + methodName);
            System.out.println("[ERROR] Test Failed Reason: " + reason);
            test.log(Status.FAIL, "❌ <b>Test case failed <br>Reason -> </b>" + reason);
            calculatedQuotes.put("Status", "Fail");
            calculatedQuotes.put("Reason",reason);
            cm.setStatus(path, rowNum, calculatedQuotes);
        }
        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
    } catch (Exception e) {
        System.out.println("[EXCEPTION] in AfterMethod: " + e.getMessage());
        e.printStackTrace();
    }

}


	@AfterClass
	public void afterClass() throws IOException {
	    t2 = Instant.now();

	    Duration duration = Duration.between(t1, t2);
	    long hours = duration.toHours();
	    long minutes = duration.toMinutesPart();
	    long seconds = duration.toSecondsPart();

	    if (test != null) {
	        String timeSummary = String.format(
	            "<div style='border:1px solid #ddd;padding:12px;border-radius:10px;background:#fefefe;'>"
	            + "<b>🏁 Finished Executing Class:</b> <span style='color:#2c3e50;'>%s</span><br>"
	            + "<b>⏱️ Total Time:</b> <span style='color:#16a085;'>%d</span> hr, "
	            + "<span style='color:#2980b9;'>%d</span> min, "
	            + "<span style='color:#8e44ad;'>%d</span> sec"
	            + "</div>",
	            className, hours, minutes, seconds
	        );
	        test.log(Status.INFO, timeSummary);
	    }

	    System.out.printf("\n---> Total time taken for execution: %d hours, %d minutes, %d seconds \n\n",
	            hours, minutes, seconds);
 
	    ExtentManager.getInstance().flush();
	    ExtentManager.removeTest();
	}

	@AfterSuite
	public void afterSuite() throws IOException, InterruptedException {
	    String reportPath = ExtentManager.getReportFilePath();
	   // System.out.printf(path +"\n"+reportPath);
	    EmailReportSender.sendReportByEmail(className, path, reportPath, input("SenderMail"), input("RecepeintMail"));
	}
}
