package Utilities;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.DataProvider;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class CommonMethods {

	String OTPPromptText = "Please enter OTP";

	private static final int TIMEOUT = 15;

	static String homeFolder = System.getProperty("user.dir");
	static WebDriver driver;
	private  ReadWriteExcelFile excel;
	private static String excelSheetName;
	private static String excelName;
	static String status;
	static String getTestName;
	public static ExtentSparkReporter sparkReporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	public static WebDriverWait wait;
	private static final int DEFAULT_TIMEOUT = 30;

	public CommonMethods(WebDriver driver, String excelName, String excelSheetName)
			throws MalformedURLException, InterruptedException {
		CommonMethods.driver = driver;
		CommonMethods.excelName = excelName;
		CommonMethods.excelSheetName = excelSheetName;
		wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
	}

	public CommonMethods(WebDriver driver) throws MalformedURLException, InterruptedException {
		CommonMethods.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
	}

	public CommonMethods(String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}
	
	public CommonMethods() {
	    // Optional: init values if needed
	}
	

	public static void waitFor(String xpath) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}

	public static void waitFor(String xpath, int second) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(second));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}

	public static boolean waitFor1(String xpath) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).isDisplayed();
	}

	public static boolean waitFor1(String xpath, int second) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(second));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).isDisplayed();
	}

	public void waitAndClick(String xpath) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
	}

	public void waitAndClick(String xpath, int second) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(second));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
	}

	public String getText(By locator) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		return driver.findElement(locator).getText();
	}

	public static String getText(String xpath, int second) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(second));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).getText();
	}

	public void JavascriptClick(By locator) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(locator));
	}

	public void JavascriptScroll(By locator) throws InterruptedException {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(locator));
		Thread.sleep(1000);
	}

	public void JavascriptScroll(int num) throws InterruptedException {
	    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, arguments[0]);", num);
		Thread.sleep(1000);
	}


	public static String AlertGetText() {
		Alert alert;
		String alertText = null;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		if (wait.until(ExpectedConditions.alertIsPresent()) != null) {
			alert = driver.switchTo().alert();
			alertText = alert.getText();
			alert.accept();
		}
		return alertText;
	}

	public static void statusListener(ITestResult result) {
		getTestName = result.getName();
		if (ITestResult.SUCCESS == result.getStatus()) {
			status = "Pass";
		}
		if (ITestResult.FAILURE == result.getStatus()) {
			status = "Fail";
		}
	}

	public void status(String status) throws IOException, InterruptedException { // ...................................
		int rowNumberForStatus = 1;
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName, excelName);
		if (status.equals("Pass")) {
			excel.setCellValue(rowNumberForStatus, 7, "Pass");
			System.out.println("Status updated as pass");
		}

		if (status.equals("Fail")) {
			excel.setCellValue(rowNumberForStatus, 7, "Fail");
			System.out.println("Status updated as fail");
//			try {
//				if (driver.findElement(By.xpath("//div[@id='ContentPlaceHolder1_dverror']")).isDisplayed()) {
//					String str = driver.findElement(By.xpath("//div[@id='ContentPlaceHolder1_dverror']")).getText();
//					System.out.println("Error string: " + str);
//					excel.setCellValue(rowNumberForStatus, 8, str);
//				}
//			} catch (Exception e) {
//				// excel.setCellValue(rowNumberForStatus, 7, e.getMessage());
//			}	
		}
		rowNumberForStatus++;
	}

	public void setStatus(String path, int rowNum, Map<String, String> calculatedValues)
			throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(path, excelSheetName, excelName);

		// Use File class to extract file name
//		File file = new File(path);
//		String fileNameWithExtension = file.getName(); // HDFClife-2025-07-15-01-15.xlsx
		// Remove extension
//		String newExcelName = fileNameWithExtension.substring(0, fileNameWithExtension.lastIndexOf("."));
//		System.out.println(newExcelName+"---------- "+excelSheetName);
		excel.setStatus(rowNum, calculatedValues);
	}

//	public void initializeReport() {
//		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-hh-mm");
//		DateFormat dateFormat3 = new SimpleDateFormat("yyyy-MM-dd");
//		Date date = new Date();
//
//		File destFile1 = new File(
//				homeFolder + "\\src\\test\\resources\\Reports\\" + dateFormat3.format(date));
//		if (!destFile1.exists()) {
//			destFile1.mkdir();
//		}
//		sparkReporter = new ExtentSparkReporter(destFile1+"\\" + dateFormat.format(date) + ".html");
//		sparkReporter.config().setDocumentTitle("Test Results");
//		sparkReporter.config().setReportName("Automation Report");
//		sparkReporter.config().setTheme(Theme.DARK);
//		extent = new ExtentReports();
//		extent.attachReporter(sparkReporter);
//		extent.setSystemInfo("Tester", "Kamlesh Gupta");
//	}

	public static String takeScreenshot(String className) throws IOException {
		// public String takeScreenshot(String getClassName) throws IOException {
		String dest = null;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
		DateFormat dateFormat1 = new SimpleDateFormat("yyyy-MM-dd hh");
		DateFormat dateFormat3 = new SimpleDateFormat("yyyy-MM-dd");
		Date date = new Date();

		File destFile1 = new File(homeFolder + "\\src\\test\\resources\\Screenshot\\" + dateFormat3.format(date) + "\\"
				+ className + "\\" + dateFormat1.format(date));
		if (!destFile1.exists()) {
			destFile1.mkdir();
		}

		try {
			File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File DestinationFile1 = new File(destFile1 + "\\" + dateFormat.format(date) + ".png");
			FileUtils.copyFile(scrFile, DestinationFile1);
			dest = DestinationFile1.getAbsolutePath();
//			if (!destFile3.exists()) {
//				destFile3.mkdir();
//				File DestinationFile2 = new File(destFile3 + "\\" + dateFormat.format(date) + ".png");
//				FileUtils.copyFile(scrFile, DestinationFile2);
//			}

		} catch (Exception e) {
			System.out.println("Exception while taking screenshot: " + e.getMessage());
		}
//		try {
//			Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
//			BufferedImage screenFullImage = new Robot().createScreenCapture(screenRect);
//			ImageIO.write(screenFullImage, "png", new File(destFile3 + "\\" + dateFormat.format(date) + ".png"));
//		} catch (Exception e) {
//
//		}

		return dest;
	}

	public String excelOutput(String excelSheetName) throws IOException {
		// public String takeScreenshot(String getClassName) throws IOException {
		String dest = null;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd--HH-mm-ss");
		DateFormat dateFormat3 = new SimpleDateFormat("yyyy-MM-dd");
		Date date = new Date();

		File destFile = new File(
				homeFolder + "\\src\\test\\resources\\Reports\\ExcelReports\\" + dateFormat3.format(date));
		if (!destFile.exists()) {
			destFile.mkdir();
		}
		File DestinationFile = new File(destFile + "\\" + excelSheetName + "\\" + dateFormat.format(date) + ".xlsx");

		File scrFile = new File(homeFolder + "\\src\\test\\resources\\ExcelData\\" + excelSheetName + ".xlsx");
		FileUtils.copyFile(scrFile, DestinationFile);
		dest = DestinationFile.getAbsolutePath();
		System.out.println("Created excel output file ---> " + dest);
		return dest;
	}

	public void switchToChildWindowHandle(String parentWindowHandle) {
		Set<String> allWindowHandles = driver.getWindowHandles();
		for (String childWindowHandle : allWindowHandles) {
			if (!parentWindowHandle.equals(childWindowHandle)) {
				driver.switchTo().window(childWindowHandle);
			}
		}
	}

	@DataProvider(name = "search") // ..............................................
	public Object[][] loginData(Method method) throws IOException, InterruptedException {
		// rowNumber++;
		excel = new ReadWriteExcelFile();

		//System.out.println(excelName + ",.. " + excelSheetName);
		excel.setExcelFile(excelSheetName, excelName);
		Object[][] data = excel.getExcelDataUsingDataProvider();

		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				System.out.print(data[i][j] + ", ");
			}
			System.out.println();
		}

		return data;
	}

	@DataProvider(name = "usernamePassword")
	public Object[][] usernamePassword() throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName);
		Object[][] data = excel.getExcelUsernamePassword();
		return data;
	}

	@DataProvider(name = "forgotUsernamePassword")
	public Object[][] forgotUsernamePassword(Method m) throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName);
		Object[][] data;
		if (String.valueOf(m).contains("ForgotUserID")) {
			data = excel.getForgotUsernamePassword("FolioNo");
		} else
			data = excel.getForgotUsernamePassword("Username");
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				System.out.print(data[i][j] + ", ");
			}
			System.out.println();
		}
		return data;
	}

	public void NewPassword(String newPassword, String column) throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile("UsernamePassword");
		excel.setNewPassword(newPassword, column);
	}

	public String getDataUsingColumnName(String excelSheetName, String columnValue)
			throws IOException, InterruptedException {
//		 System.out.println(excelName + ",.. " + excelSheetName+ ",.. " +
//		 columnValue);
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName, excelName);
		return excel.getDataUsingColumnName(columnValue);
	}

	public void addToReportInExcel(Map<Integer, Object[]> map, String excelSheetName, String excelName)
			throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName, excelName);
		excel.writeToReport(map);
	}

	public List<String> getClasses(String excelSheetName) throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName);
		List<String> data = excel.getClassesFromExcel();
		return data;
	}

	public void deleteAllRowExceptFirst(String excelSheetName, String excelName)
			throws IOException, InterruptedException {
		excel = new ReadWriteExcelFile();
		excel.setExcelFile(excelSheetName, excelName);
		excel.deleteAllRowExceptFirst();
	}

	public String displayOTPPrompt(int timeOutInSeconds, int sleepInSeconds) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.promptResponse=prompt('" + OTPPromptText + "');");

		long timeOutInMillis = timeOutInSeconds * 1000;
		long sleepInMillis = sleepInSeconds * 1000;
		long startTime = System.currentTimeMillis();

		while (isOTPPromptPresent(OTPPromptText) && ((System.currentTimeMillis() - startTime) < timeOutInMillis)) {
			Thread.sleep(sleepInMillis);
		}

		String OTP = (String) js.executeScript("return window.promptResponse");
		return OTP;
	}

	boolean isOTPPromptPresent(String OTPPromptText) {
		try {
			Alert prompt = driver.switchTo().alert();
			if (prompt.getText() != null && prompt.getText().equals(OTPPromptText))
				return true;
		} catch (NoAlertPresentException e) {
			return false;
		}
		return false;
	}

	public static String generatePassword() {
		// System.out.println("Generating password using random() : ");
		// System.out.print("Your new password is : ");
		// A strong password has Cap_chars, Lower_chars,
		// numeric value and symbols. So we are using all of
		// them to generate our password
		int len = 3;
		String Capital_chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String Small_chars = "abcdefghijklmnopqrstuvwxyz";
		String numbers = "0123456789";
		String symbols = "!@#$%^&*";
		// Using random method
		Random rndm_method = new Random();
		char[] password1 = new char[len];
		char[] password2 = new char[len];
		char[] password3 = new char[len];
		char[] password4 = new char[len];
		for (int i = 0; i < len; i++) {
			password1[i] = Capital_chars.charAt(rndm_method.nextInt(Capital_chars.length()));
			password2[i] = Small_chars.charAt(rndm_method.nextInt(Small_chars.length()));
			password3[i] = numbers.charAt(rndm_method.nextInt(numbers.length()));
			password4[i] = symbols.charAt(rndm_method.nextInt(symbols.length()));
		}
		return String.valueOf(password1).concat(String.valueOf(password2)).concat(String.valueOf(password3))
				.concat(String.valueOf(password4));
	}

	public void safeClick(By locator) throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
//			System.out.println("Click failed, attempting JS click: " + e.getMessage());
			WebElement element = driver.findElement(locator);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}
	
	public void clickIfVisible(By locator) {
	    try {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
	    } catch (TimeoutException e) {
	        // Element not found in 5 seconds — silently continue
	    }
	}
	
	public void doubleClick(By locator) {
	    try {
	        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
	        
	        // Try using Actions class
	        Actions actions = new Actions(driver);
	        actions.doubleClick(element).perform();
	        
	    } catch (Exception e1) {
	        System.out.println("⚠️ Actions double-click failed, retrying with JavaScript... " + e1.getMessage());

	        try {
	            Thread.sleep(1000); // fallback delay
	            WebElement element = driver.findElement(locator);

	            // Scroll into view and attempt JS double-click
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	            ((JavascriptExecutor) driver).executeScript(
	                "var evt = new MouseEvent('dblclick', {bubbles: true, cancelable: true}); arguments[0].dispatchEvent(evt);", 
	                element
	            );

	        } catch (Exception e2) {
	            System.out.println("❌ JS double-click also failed: " + e2.getMessage());
	        }
	    }
	}


	public void typeAndWait(By locator, String input) {
		try {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			element.sendKeys(Keys.CONTROL + "a");
			element.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(1000); // 1 second pause after input
			element.sendKeys(input);
		} catch (Exception e) {
			System.out.println("Failed to type in element: " + locator);
		}
	}

	public void typeAndWait(By locator, String input, String key) {
		try {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			element.clear();
			element.sendKeys(input);
			if (key != null) {
				element.sendKeys(Keys.ARROW_DOWN);
				Thread.sleep(1000); // 1 second pause after input
				element.sendKeys(Keys.ENTER);
			}
		} catch (Exception e) {
			System.out.println("Failed to type in element: " + locator);
		}
	}

	public void selectDropdownByVisibleText(By locator, String visibleText) {
		try {
			WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			new Select(dropdown).selectByVisibleText(visibleText);
		} catch (Exception e) {
			System.out.println("Dropdown selection failed: " + e.getMessage());
		}
	}
	
	// -----------------------------------       🕑 WAIT HELPERS         -------------------------------

	public void waitForElementToBeVisible(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
    public WebElement waitForElementToBeVisible(By locator, int timeoutInSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
	
	public void waitForPresenceOfElement(By locator) {
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	
	public WebElement waitForPresenceOfElement(By locator, int timeoutInSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
	}

    public void waitAndClick(By locator, int timeoutInSeconds) {
        waitForElementToBeVisible(locator, timeoutInSeconds).click();
    }

    public String getText(By locator, int timeoutInSeconds) {
        return waitForElementToBeVisible(locator, timeoutInSeconds).getText();
    }

    public void typeText(By locator, String input, boolean pressEnter) {
        WebElement element = waitForElementToBeVisible(locator, DEFAULT_TIMEOUT);
        element.clear();
        element.sendKeys(input);
        if (pressEnter) element.sendKeys(Keys.ENTER);
    }

 // ------------ ⏳ ALERT HANDLING -----------------
    public static String getAlertTextAndAccept() {
        try {
            Alert alert = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.alertIsPresent());
            String text = alert.getText();
            alert.accept();
            return text;
        } catch (TimeoutException e) {
            System.out.println("No alert found.");
            return null;
        }
    }
    

    // ------------ 🪟 WINDOW HANDLING ---------------
    public void switchToChildWindow(String parentHandle) {
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }
    
	public void renameDownloadedFileWithTimestamp(String folderPath, String originalFilename) {
		try {
			File dir = new File(folderPath);
			File originalFile = new File(folderPath + File.separator + originalFilename);

			int maxWaitSeconds = 15;
			int waited = 0;

			// Wait until file appears
			while (!originalFile.exists() && waited < maxWaitSeconds) {
				Thread.sleep(1000);
				waited++;
			}

			if (!originalFile.exists()) {
				System.out.println("❌ File not found after waiting: " + originalFilename);
				return;
			}

			String timestamp = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
			String baseName = originalFilename.substring(0, originalFilename.lastIndexOf('.'));
			String extension = originalFilename.substring(originalFilename.lastIndexOf('.'));
			String newFileName = baseName + "-" + timestamp + extension;

			File renamedFile = new File(folderPath + File.separator + newFileName);

			if (originalFile.renameTo(renamedFile)) {
				System.out.println("✅ Downloaded file renamed to: " + newFileName);
			} else {
				System.out.println("❌ Failed to rename file.");
			}
		} catch (Exception e) {
			System.out.println("❌ Exception in renameDownloadedFileWithTimestamp:");
			e.printStackTrace();
		}
	}
	
	
    public void validateAndSelectDates(String depDateStr, String retDateStr) throws InterruptedException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
        LocalDate today = LocalDate.now();
        
     // Click date box
        driver.findElement(By.xpath("//span[contains(text(),'Departure')]")).click();
        
        LocalDate depDate = LocalDate.parse(depDateStr, formatter);
        // ✅ Validations
        if (depDate.isBefore(today)) {
            System.out.println("❌ Departure date cannot be in the past.");
            return;
        }
        // Select Departure Date
        selectDateFromCalendar(depDate);

        if(retDateStr!=null) {
	        LocalDate retDate = LocalDate.parse(retDateStr, formatter);
	        if (retDate.isBefore(depDate)) {
	            System.out.println("❌ Return date cannot be before Departure date.");
	            return;
	        }
	        // Select Return Date
	        selectDateFromCalendar(retDate);
        }
    }

    public static void selectDateFromCalendar(LocalDate targetDate) {
        DateTimeFormatter monthYearFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
        String targetMonthYear = targetDate.format(monthYearFormatter);
        int targetDay = targetDate.getDayOfMonth();

        while (true) {
            WebElement monthYearElement = driver.findElement(By.xpath("(//div[@class='DayPicker-Caption'])[1]"));
            String displayedMonthYear = monthYearElement.getText().trim();

            if (displayedMonthYear.equalsIgnoreCase(targetMonthYear)) {
                break;
            }

            // Convert displayed and target to LocalDate for comparison
            YearMonth displayed = YearMonth.parse(displayedMonthYear, monthYearFormatter);
            YearMonth target = YearMonth.from(targetDate);

            if (displayed.isBefore(target)) {
                // Click next
                driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
            } else {
                // Click previous
                driver.findElement(By.xpath("//span[@aria-label='Previous Month']")).click();
            }
        }

        // Once correct month-year is displayed, select the day
        try {
            List<WebElement> allDays = driver.findElements(By.xpath("//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))]//p[text()='" + targetDay + "']"));
            if (!allDays.isEmpty()) {
                allDays.get(0).click();
            } else {
                System.out.println("❌ Date " + targetDay + " is not selectable.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error while selecting date: " + e.getMessage());
        }
    }


}
