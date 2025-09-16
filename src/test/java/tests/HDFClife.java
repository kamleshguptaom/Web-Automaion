package tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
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

public class HDFClife {

	private WebDriver driver;
	CommonMethods cm;
	private static ExtentTest test;
	WebDriverWait wait;
	ChromeOptions options;

	private String excelName = "HDFClife"; // without .xlsx
	private String excelSheetName = "Testcase1";
	private String path;
	String methodName;
	private String className = (new Exception().getStackTrace()[0].getClassName()).replace("tests.", "");
	private int i = 1;
	private int rowNum;
	static String homeFolder = System.getProperty("user.dir");
	private static Instant t1;
	private static Instant t2;
	private static String calculatedQuotes;
	private static String downloadPath;

	static String PremiumText;
	static String SumAssuredText;
	static String OnMaturityText;
	static String Coverage;
	static String CoverageyearsText;

	private String input(String input) throws IOException, InterruptedException {
		return cm.getDataUsingColumnName("Details", input);
	}

	@BeforeClass
	private void setup() throws Exception {		
		
		// Define download path
		downloadPath = System.getProperty("user.dir") + "/src/test/resources/downloads/generatedQuotes";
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

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);

		// Launch browser
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();

		// Initialize wait
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		
		// Initialize CommonMethods, Excel Path, and Reporting
		cm = new CommonMethods(driver, excelName, excelSheetName);
		path = cm.excelOutput(this.getClass().getSimpleName());
//		System.out.println("Excel Output Path: " + path);

		test = ExtentManager.getInstance().createTest(this.getClass().getSimpleName());
		ExtentManager.setTest(test);
		test.log(Status.INFO, "Started executing class → " + className);

		System.out.println("[INFO] Setup completed and browser launched .\n");

		// Navigate to URL from Excel > Details Sheet
		driver.get(input("URL"));
		test.log(Status.INFO,"Navigated to URL:" + input("URL"));
		System.out.println("[INFO] Navigated to URL: "+ input("URL")+"\n");
				
		// Start execution timer
		t1 = Instant.now();
				
		test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	}

	
	@Test(dataProvider = "search", dataProviderClass = CommonMethods.class)// retryAnalyzer = Utilities.Retry.class)
	public void executeTestcases(String ProductCategory, String ProductName, String DOB, String Gender,
	                             String PlanOption, String ExistingCustomer, String PremiumFrequency, String PremiumAmount,
	                             String PremiumTerm, String FundsToBeAllocated, String Fname, String Lname,
	                             String Email, String Mob, String Nationality, String ResidentStatus, String State) throws Exception {

				
	    methodName = new Exception().getStackTrace()[0].getMethodName();
	    test.log(Status.INFO, "<br>✅ <b>Starting Test Case: " + methodName + "</b><br>TestCase ➤ " + i);

	    rowNum = i;
	    
	    System.out.println("\nTestCase ---> " + i);
		
		
		/*
		 * StringBuilder html = new StringBuilder(); html.
		 * append("<div style='border:1px solid #ccc;padding:12px;border-radius:10px;background:#f9f9f9;font-size:14px;'>"
		 * ) .append("<b>📋 Customer Quote Summary:</b><br><br>");
		 * html.append("<b>📦 Product Details:</b><br><ul>"); if (ProductCategory !=
		 * null && !ProductCategory.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(ProductCategory))
		 * html.append("<li>✅ <b>Product Category:</b> ").append(ProductCategory).append
		 * ("</li>"); if (ProductName != null && !ProductName.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(ProductName))
		 * html.append("<li>✅ <b>Product Name:</b> ").append(ProductName).append("</li>"
		 * ); if (PlanOption != null && !PlanOption.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(PlanOption))
		 * html.append("<li>✅ <b>Plan Option:</b> ").append(PlanOption).append("</li>");
		 * if (AnnualIncome != null && !AnnualIncome.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(AnnualIncome))
		 * html.append("<li>✅ <b>Annual Income:</b> ").append(AnnualIncome).append(
		 * "</li>"); if (ExistingCustomer != null && !ExistingCustomer.trim().isEmpty()
		 * && !"NA".equalsIgnoreCase(ExistingCustomer))
		 * html.append("<li>✅ <b>Existing Customer:</b> ").append(ExistingCustomer).
		 * append("</li>"); if (PremiumFrequency != null &&
		 * !PremiumFrequency.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(PremiumFrequency))
		 * html.append("<li>✅ <b>Premium Frequency:</b> ").append(PremiumFrequency).
		 * append("</li>"); if (PremiumAmount != null && !PremiumAmount.trim().isEmpty()
		 * && !"NA".equalsIgnoreCase(PremiumAmount)) html.
		 * append("<li>✅ <b>Premium:</b> <span style='color:green;font-weight:bold;'>").
		 * append(PremiumAmount).append("</span></li>"); if (PremiumTerm != null &&
		 * !PremiumTerm.trim().isEmpty() && !"NA".equalsIgnoreCase(PremiumTerm))
		 * html.append("<li>✅ <b>Premium Term:</b> ").append(PremiumTerm).append("</li>"
		 * );
		 * 
		 * if (AdditionalRider != null && !AdditionalRider.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(AdditionalRider))
		 * html.append("<li>✅ <b>Additional Riders:</b> ").append(AdditionalRider).
		 * append("</li>");
		 * 
		 * if (DeathBenefitMultiple != null && !DeathBenefitMultiple.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(DeathBenefitMultiple))
		 * html.append("<li>✅ <b>Death Benefit Multiple:</b> ").append(
		 * DeathBenefitMultiple).append("</li>"); if (FundsToBeAllocated != null &&
		 * !FundsToBeAllocated.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(FundsToBeAllocated)) html.
		 * append("<li>✅ <b>Funds To Be Allocated:</b> <span style='color:blue;font-weight:bold;'>"
		 * ).append(FundsToBeAllocated).append("</span></li>");
		 * html.append("</ul><b>🧑 Customer Details:</b><br><ul>"); if (DOB != null &&
		 * !DOB.trim().isEmpty() && !"NA".equalsIgnoreCase(DOB))
		 * html.append("<li>✅ <b>DOB:</b> ").append(DOB).append("</li>"); if (Gender !=
		 * null && !Gender.trim().isEmpty() && !"NA".equalsIgnoreCase(Gender))
		 * html.append("<li>✅ <b>Gender:</b> ").append(Gender).append("</li>"); if
		 * (ExistingCustomer != null && !ExistingCustomer.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(ExistingCustomer))
		 * html.append("<li>✅ <b>Existing Customer:</b> ").append(ExistingCustomer).
		 * append("</li>"); if (Fname != null && !Fname.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(Fname))
		 * html.append("<li>✅ <b>First Name:</b> ").append(Fname).append("</li>"); if
		 * (Lname != null && !Lname.trim().isEmpty() && !"NA".equalsIgnoreCase(Lname))
		 * html.append("<li>✅ <b>Last Name:</b> ").append(Lname).append("</li>"); if
		 * (Email != null && !Email.trim().isEmpty() && !"NA".equalsIgnoreCase(Email))
		 * html.append("<li>✅ <b>Email:</b> ").append(Email).append("</li>"); if (Mob !=
		 * null && !Mob.trim().isEmpty() && !"NA".equalsIgnoreCase(Mob))
		 * html.append("<li>✅ <b>Mobile:</b> ").append(Mob).append("</li>"); if
		 * (Nationality != null && !Nationality.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(Nationality))
		 * html.append("<li>✅ <b>Nationality:</b> ").append(Nationality).append("</li>")
		 * ; if (ResidentStatus != null && !ResidentStatus.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(ResidentStatus))
		 * html.append("<li>✅ <b>Resident Status:</b> ").append(ResidentStatus).append(
		 * "</li>"); if (State != null && !State.trim().isEmpty() &&
		 * !"NA".equalsIgnoreCase(State))
		 * html.append("<li>✅ <b>State:</b> ").append(State).append("</li>");
		 * html.append("</ul></div>"); // Finally log all in a single test.info
		 * test.info(html.toString());
		 */


	  
	        int step = 1;
	        cm.waitForElementToBeVisible(By.xpath("//h2[contains(text(),'Product Category')]"));
	        test.log(Status.PASS, step++ + ". Waited for 'Product Category' section to be visible.");

	        cm.typeAndWait(By.xpath("((//h2[contains(text(),'Product Category')]//parent::div)//following-sibling::div/div/div/div/input)[1]"),
	                ProductCategory, "Key");
	        test.log(Status.INFO, step++ + ". Entered Product Category: **" + ProductCategory + "**");

	        cm.typeAndWait(By.xpath("(//h2[contains(text(),'Product Category')]//parent::div//following-sibling::div)[11]/div/div/div/div/input"),
	                ProductName, "Key");
	        test.log(Status.INFO, step++ + ". Entered Product Name: **" + ProductName + "**");

	        Thread.sleep(500);

	        cm.typeAndWait(By.xpath("(//label[contains(text(),'DOB')])[2]//following-sibling::div/div/div/input"), DOB);
	        test.log(Status.INFO, step++ + ". Entered DOB: **" + DOB + "**");

	        cm.safeClick(By.xpath("(//label[contains(text(),'" + Gender + "')])[1]"));
	        test.log(Status.INFO, step++ + ". Selected Gender: **" + Gender + "**");
	     
	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());

	        cm.JavascriptScroll(By.xpath("(//label[contains(text(),'DOB')])[2]//following-sibling::div/div/div/input"));
	        if (PlanOption != null && !PlanOption.isEmpty()) {
	            cm.safeClick(By.xpath("//label[contains(text(),'Option')]//parent::div//label[contains(text(),'" + PlanOption + "')]"));
	            test.log(Status.INFO, step++ + ". Selected Plan Option: **" + PlanOption + "**");
	        }
//	        if (ProductCategory.equalsIgnoreCase("Protection") && ProductCategory.equalsIgnoreCase("HDFC Life Click 2 Protect Elite Plus")) {
//	        	cm.safeClick(By.xpath("//label[contains(text(),'annual income')]//following-sibling::div//input[contains(@value,'"+AnnualIncome+"')]//preceding-sibling::a"));
//	 	        test.log(Status.INFO, step++ + ". Selected Annual Income  greater than or equal to 10 Lakhs?: **" + AnnualIncome + "**");
//	        }
	      
	        
//	        if (ProductCategory.equalsIgnoreCase("Protection") && ProductCategory.equalsIgnoreCase("HDFC Life Click 2 Protect Super")) {
//	        	cm.JavascriptScroll(By.xpath("//label[contains(text(),'Death benefit as instalment option')]"));
//	        	if (AdditionalRider.equalsIgnoreCase("None")) {
//	        		cm.safeClick(By.xpath("//label[contains(text(),'HDFC Life LiveWell Rider')]/preceding-sibling::span/a"));
//	        		test.log(Status.INFO, step++ + ". Selected Additional Rider: **" + AdditionalRider + "**");
//	        	}
//	        	
//	        }
	        
	        if (ProductCategory.equalsIgnoreCase("Combi")) {
	            
	        } else {
	        	try {
	        		cm.typeAndWait(By.xpath("(//input[contains(@id,'premiumid')])[1]"), PremiumAmount);
	        	}catch(Exception e) {
	        		cm.typeAndWait(By.xpath("(//input[contains(@id,'sumAssuredid')])[1]"), PremiumAmount);
	        	}
	            test.log(Status.INFO, step++ + ". Entered Premium: **" + PremiumAmount + "**");
	        }
	        if (ProductCategory.equalsIgnoreCase("Pension") && ProductName.equalsIgnoreCase("HDFC Life Smart Pension Plan")) {
	        	cm.typeAndWait(By.xpath("//input[contains(@id,'termid')]"), PremiumTerm);
	        	test.log(Status.INFO, step++ + ". Entered Premium Term: **" + PremiumTerm + "**");
	        }
	        
	        if (ProductCategory.equalsIgnoreCase("Pension") && ProductName.equalsIgnoreCase("HDFC Life Smart Pension Plan")) {
	        	cm.typeAndWait(By.xpath("//input[contains(@name,'Individual Preserver Pension Fund')]"), FundsToBeAllocated);
	        	test.log(Status.INFO, step++ + ". Entered Funds To Be Allocated: **" + FundsToBeAllocated + "**");
	        }
	        
	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
	        Thread.sleep(2000);
	        
	        cm.JavascriptScroll(By.id("fname_id"));
	        
		    if(i==1) {
		        cm.typeAndWait(By.id("fname_id"), Fname);
		        cm.typeAndWait(By.id("lname_id"), Lname);
		        cm.typeAndWait(By.id("email_id"), Email);
		        cm.typeAndWait(By.id("mobno_id"), Mob);
		       
		        cm.typeAndWait(By.xpath("((//label[contains(text(),'Nationality')]//parent::div)//following-sibling::div/div/div/input)[1]"),
		                Nationality, "Key");
		        cm.typeAndWait(By.xpath("((//label[contains(text(),'Resident Status')]//parent::div)//following-sibling::div/div/div/input)[1]"),
		                ResidentStatus, "Key");
		        cm.typeAndWait(By.xpath("((//label[contains(text(),'State')]//parent::div)//following-sibling::div/div/div/input)[1]"),
		                State, "Key");
	//	        if (ProductCategory.equalsIgnoreCase("Investment") && ProductName.equalsIgnoreCase("HDFC Life Smart Protect Plan")) {
	//	        	cm.typeAndWait(By.xpath("((//label[contains(text(),'Education')]//parent::div)//following-sibling::div/div/div/input)[1]"), Mob,"Key");
	//	        	cm.typeAndWait(By.xpath("((//label[contains(text(),'Occupation')]//parent::div)//following-sibling::div/div/div/input)[1]"), Mob, "Key");
	//	        }
		        
		        StringBuilder customerInfo = new StringBuilder();
		        customerInfo.append("<div style='background:#fdfdfd;'>")
		            .append("<b>🧾 ").append(step++).append(" - Entered Customer Details:</b><br><ul>");
		        if (Fname != null && !Fname.trim().isEmpty() && !"NA".equalsIgnoreCase(Fname))
		            customerInfo.append("<li>First Name: ").append(Fname).append("</li>");
		        if (Lname != null && !Lname.trim().isEmpty() && !"NA".equalsIgnoreCase(Lname))
		            customerInfo.append("<li>Last Name: ").append(Lname).append("</li>");
		        if (Email != null && !Email.trim().isEmpty() && !"NA".equalsIgnoreCase(Email))
		            customerInfo.append("<li>Email: ").append(Email).append("</li>");
		        if (Mob != null && !Mob.trim().isEmpty() && !"NA".equalsIgnoreCase(Mob))
		            customerInfo.append("<li>Mobile: ").append(Mob).append("</li>");
		        if (Nationality != null && !Nationality.trim().isEmpty() && !"NA".equalsIgnoreCase(Nationality))
		            customerInfo.append("<li>Nationality: ").append(Nationality).append("</li>");
		        if (ResidentStatus != null && !ResidentStatus.trim().isEmpty() && !"NA".equalsIgnoreCase(ResidentStatus))
		            customerInfo.append("<li>Resident Status: ").append(ResidentStatus).append("</li>");
		        if (State != null && !State.trim().isEmpty() && !"NA".equalsIgnoreCase(State))
		            customerInfo.append("<li>State: ").append(State).append("</li>");
		        customerInfo.append("</ul></div>");
		        // Final log with all details
		        test.log(Status.INFO, customerInfo.toString());
	
		        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
		        Thread.sleep(2000);
		    }
		    i++;
	        
	        cm.safeClick(By.id("calcPremium"));
	        Thread.sleep(2000);
	        cm.JavascriptScroll(By.id("calcPremium"));
	        test.log(Status.PASS, step++ + ". Clicked on 'Calculate Premium' button.");

//	        cm.safeClick(By.xpath("(//div[not(contains(@style, 'display: none'))]/div/a[contains(text(), 'View Illustration')])[2]"));
//	        test.log(Status.PASS, step++ + ". Clicked on 'View Illustration' link.");
	        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());

	        calculatedQuotes = cm.getText(By.xpath("//*[@id='generic']/div[16]/div[2]/div[1]"));
	        test.log(Status.INFO, step++ + ". Generated Quotes: \n" + calculatedQuotes);

	        PremiumText = cm.getText(By.xpath("(//span[contains(@id,'premium_id')])[1]"));
	        SumAssuredText = cm.getText(By.xpath("(//span[contains(@id,'sumAssured_id')])[1]"));
	        OnMaturityText = String.valueOf(Long.parseLong(PremiumText.replaceAll("[^\\d]", ""))+Long.parseLong(SumAssuredText.replaceAll("[^\\d]", "")));
	        Coverage = cm.getText(By.xpath("(//p[contains(@id,'term_id')])[1]"));
	        CoverageyearsText = Pattern.compile("(\\d+\\s*yrs)").matcher(Coverage).find()
					? Pattern.compile("(\\d+\\s*yrs)").matcher(Coverage).replaceAll("$1")
					: "";
	        
	        test.log(Status.PASS, 
	        	    "<b>" + (step++) + ". ✔️ Quote Summary:</b><br>" +
	        	    "<ul>" +
	        	        "<li><b>Premium:</b> <span style='color:green;'>" + PremiumText + "</span></li>" +
	        	        "<li><b>Sum Assured:</b> <span style='color:blue;'>" + SumAssuredText + "</span></li>" +
	        	        "<li><b>On Maturity:</b> <span style='color:cyan;'>" + OnMaturityText + "</span></li>" +
	        	        "<li><b>Coverage:</b> <span style='color:purple;'>" + Coverage + "</span></li>" +
	        	    "</ul>"
	        	);
	   
	}

	
@AfterMethod
public void AfterMethod(ITestResult result) throws IOException, InterruptedException {
    // Prepare default fallback values
    String premium = (PremiumText != null) ? PremiumText : "N/A";
    String sumAssured = (SumAssuredText != null) ? SumAssuredText : "N/A";
    String maturity = (OnMaturityText != null) ? OnMaturityText: "N/A";
    String coverage = (CoverageyearsText != null) ? CoverageyearsText : "N/A";

    Map<String, String> calculatedQuotes = new HashMap<>();
    calculatedQuotes.put("Premium", premium); 
    calculatedQuotes.put("Sum Assured", sumAssured);
    calculatedQuotes.put("On Maturity", maturity);
    calculatedQuotes.put("Coverage in yrs", coverage.replaceAll("[^\\d]", ""));
    calculatedQuotes.put("View/Comments", " ");
    
    try {
        
        if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("[INFO] Test Passed: " + methodName);
            calculatedQuotes.put("Status", "Pass");
            cm.setStatus(path, rowNum, calculatedQuotes);
            test.log(Status.PASS, "🎉 Test Case Passed: " + methodName);
        } else if (result.getStatus() == ITestResult.FAILURE) {
            String errorMessage = (result.getThrowable() != null) ? result.getThrowable().getMessage() : "Unknown Error";
            String reason = errorMessage.contains("Build info:") ? errorMessage.split("Build info:")[0] : errorMessage;
            System.out.println("[ERROR] Test Failed: " + methodName);
            System.out.println("[ERROR] Test Failed Reason: " + reason);
            test.log(Status.FAIL, "❌ <b>Test case failed <br>Reason -> </b>" + reason);
            calculatedQuotes.put("Status", "Fail");
            calculatedQuotes.put("Reason", reason);
            cm.setStatus(path, rowNum, calculatedQuotes);
            
        }
        test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(CommonMethods.takeScreenshot(this.getClass().getSimpleName())).build());
    } catch (Exception e) {
        System.out.println("[EXCEPTION] in AfterMethod: " + e.getMessage());
        e.printStackTrace();
    }
    
    // Rename downloaded file
//    cm.renameDownloadedFileWithTimestamp(downloadPath, "Illustration.pdf");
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
