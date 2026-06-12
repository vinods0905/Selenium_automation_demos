package com.MyTests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Login_Logout_OHRM_Project {
	String expUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	String actUrl;

	WebDriver driver;

	ExtentSparkReporter htmlReport;
	// Report file
	ExtentReports report;
	// Actual report
	ExtentTest test;

	@Test(dataProvider = "getLoginData", dataProviderClass = ReadDataFromExcel.class)
	public void login(String un, String ps) throws InterruptedException, IOException {

		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(un);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(ps);
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(5000);
		Date currentdate = new Date();
		String screenshotfilename = currentdate.toString().replace("", "-").replace(":", "-");
		File screenShotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenShotFile, new File("D:\\vinod_s\\Courses\\Automation_testing_starAgile\\webdriver\\"
				+ "Vinod_subramanian_SeleniumDemos\\MyMavenProject\\screenshot\\" + screenshotfilename + ".png"));
		// screenshot is stored in the object screenShot
		System.out.println("Screenshot taken");

		actUrl = driver.getCurrentUrl();
		Assert.assertEquals(actUrl, expUrl, "Test Pass");
		test = report.createTest("Orange hrm login");
		test.log(Status.PASS, MarkupHelper.createLabel("Orange hrm login: Pass", ExtentColor.GREEN));
		test.log(Status.FAIL, MarkupHelper.createLabel("Orange hrm login: Fail", ExtentColor.RED));
		report.flush();

	}

	@AfterMethod
	public void logout() {
		if (driver.getCurrentUrl().contains("dashboard")) {

			System.out.println("Login pass");

			driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
			driver.findElement(By.partialLinkText("Log")).click();

		} else {
			// actUrl = driver.getCurrentUrl();

			System.out.println("Login fail");

		}
	}

	@BeforeClass
	public void beforeClass() {
		htmlReport = new ExtentSparkReporter("Reports\\MyProjectReport.html");
		report = new ExtentReports();
		// Attach report to file
		report.attachReporter(htmlReport);
		// environment configuration
		report.setSystemInfo("Machine Name", "Dell");
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("User", "Vinod");
		report.setSystemInfo("Browser", "Google Chrome");
		// configuration look and feel of the report
		htmlReport.config().setDocumentTitle("My Project Extend Report");
		htmlReport.config().setReportName("My Orange hrm Report");
		htmlReport.config().setTheme(Theme.DARK);
		htmlReport.config().setTimeStampFormat("EEEE MMMM dd yyyy, hh:mm a '('zzz')'");

		ChromeOptions op = new ChromeOptions();
		op.addArguments("--disable-notifications");
		driver = new ChromeDriver(op);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
