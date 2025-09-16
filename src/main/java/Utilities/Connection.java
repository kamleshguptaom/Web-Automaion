package Utilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class Connection {

	public static AndroidDriver driver;
	public static WebDriverWait wait;
	static String homeFolder = System.getProperty("user.dir");
	//static String apkPath = homeFolder+"\\src\\test\\resources\\APK\\Amazon Shopping_28.9.2.100_Apkpure.apk";

	
	@Test
	public AndroidDriver connection(String udid, String appPkg, String appAct) throws MalformedURLException, InterruptedException {

		DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("udid", udid);  // Update sesuai device Anda
        caps.setCapability("appPackage", appPkg);
        caps.setCapability("appActivity", appAct);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

		System.out.println("Appium server started...");
		return driver;

	}
	
	@Test
	public AndroidDriver connection(String deviceName, String udid, String platformVersion, String appPath) throws MalformedURLException, InterruptedException {

		DesiredCapabilities cap = new DesiredCapabilities();

		cap.setCapability("deviceName", deviceName); //Nexus_5X_API_31  Nexus_6_API_33
		cap.setCapability("udid", udid); //emulator-5554 ZD2225YVH2  emulator-5556
		cap.setCapability("platformName", "Android");
		cap.setCapability("platformVersion", platformVersion); //12   //13
		cap.setCapability("automationName", "Appium");
		cap.setCapability("app",appPath);
//		cap.setCapability("appActivity", appAct);
//		cap.setCapability("appPackage", appPkg);

		URL url = new URL("http://127.0.0.1:4723/wd/hub");
		driver = new AndroidDriver(url, cap); 

		System.out.println("Appium server started...");
		return driver;

	}
	
	@Test
	public AndroidDriver connection(String deviceName, String OSversion) throws MalformedURLException, InterruptedException {

		DesiredCapabilities cap = new DesiredCapabilities();

		cap.setCapability("deviceName",deviceName);
		cap.setCapability("os_version",OSversion);
		cap.setCapability("Project","DMart parallel testing on BrowserStack");
		cap.setCapability("build","BrowserStackDemo_build");
		cap.setCapability("name","DMart parallel testing on BrowserStack");
		
		cap.setCapability("app", "bs://02e9a0cb57e01ec3fc6dae9ba5909081dd6ffda2");

		
		final String Username="kamleshgupta_Q4lH6g";
		final String accesskey="EXBH2zF6U8sNMfpPA6sa";


		String url="https://"+ Username+":"+accesskey+"@hub-cloud.browserstack.com/wd/hub";


		
		URL url1 = new URL(url);
		driver = new AndroidDriver(url1, cap); 

		System.out.println("Appium server started...");
		return driver;

	}
	
	public static AndroidDriver connection() {
		return driver;
		
	}

}
