package com.TestNGAssignments;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class POM_OrangeHRM_Project {

	WebDriver driver;
	OrangeHrmLoginProject h1;
	AdminPage a1;

	@Test
	public void f() {
	}

	@BeforeTest
	public void beforeTest() {
		ChromeOptions opt = new ChromeOptions();
		opt.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking", "enable-automation"));
		driver = new ChromeDriver(opt);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		h1 = new OrangeHrmLoginProject(driver);
		h1.openSite();
		h1.adminLogin();
		a1 = new AdminPage(driver);
		int menuCount = a1.getLeftMenuOptionsCount();
		System.out.println("Number of menu options: " + menuCount); // Should print 12
		a1.searchByUserName("Admin");
		a1.searchByUserRole("Admin");
		a1.searchByUserStatus("Enabled");

	}

	@AfterTest
	public void afterTest() {

		// driver.close();
	}

}
