package Utilities;

import java.io.IOException;
import java.net.MalformedURLException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

public class ListenersTestNG implements ITestListener  {

	String homeFolder;
	static WebDriver driver;


	//static ExtentReport er = new ExtentReport(driver);

//	public static void reportLog(String msg) {
//		ExtentReport.reportLog(msg);
//	}

//	public static void AddSS(String ImageDest) {
//		ExtentReport.AddSS(ImageDest);
//	}

//	public void onStart(ITestContext context) {
//		// System.out.println(context.getName()+" started ");
//		/*
//		 * try { BrowserStartStop.browserStart(); } catch (IOException e) { // TODO
//		 * Auto-generated catch block e.printStackTrace(); }
//		 */
//		//er.createReport();
//	}

//	public void onFinish(ITestContext context) {
//		// System.out.println(context.getName());
//		// BrowserStartStop.browserClose();
//		//er.endReport();
//	}

	public void onTestStart(ITestResult result) {
		//System.out.println(result.getTestClass() + " " + "Started test ==> " + result.getName());
		 CommonMethods.test.log(Status.INFO,result.getName().toUpperCase()+" STARTED");
		//er.reportLog("\n\n" + "Test started : " + result.getName());
		//takeScreenshot(result.getTestClass());
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Successfully completed test ==> " + result.getName());
		// cm.takeScreenshot();
	//	CommonMethods.statusListener(result);
//		try {
//		//	CommonMethods.takeScreenshot(result.getTestClass());
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		//er.reportLog("Test completed successfully : " + result.getName() + "\n\n");
		
		 CommonMethods.test.log(Status.PASS,result.getName().toUpperCase()+" PASSED");
		 
//		try {
//			String path = CommonMethods.excelOutput();
//			System.out.println(path);
//			CommonMethods.setStatus(path, "Pass");
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
	}

	public void onTestFailure(ITestResult result) {
		//System.out.println("Failed test ==> " + result.getName());
		// cm.takeScreenshot();
		//CommonMethods.statusListener(result);
		String s = result.getThrowable().getMessage();
		String[] str = {};
		str = s.split("interval");
		System.out.println("Test failed. \n Encountered error: "+str);
		
		CommonMethods.test.log(Status.FAIL,result.getThrowable().getMessage());
        CommonMethods.test.log(Status.FAIL,MarkupHelper.createLabel(result.getName().toUpperCase()+" FAILED",ExtentColor.RED));

        try {
            CommonMethods.test.addScreenCaptureFromPath(CommonMethods.takeScreenshot(result.getName()));
         
        } catch (IOException e) {
            e.printStackTrace();
        }
        
		//er.reportLog("Test failed : " + result.getName() + "    ---    failed due to " + "\n" + str[0] + "\n\n");
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("TestSkipped Method executed ===> " + result.getName());
		String s = result.getThrowable().getMessage();
		CommonMethods.test.log(Status.SKIP,MarkupHelper.createLabel(result.getName().toUpperCase()+" SKIPPED",ExtentColor.PURPLE));
		CommonMethods.test.log(Status.INFO,s);
		// String[] str = s.split("Session");
		//er.reportLog("Test skipped : " + result.getName() + "    ---    failed due to " + "\n" + s);
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("onTestFailedButWithinSuccessPercentage " + result.getName());
	}

}
