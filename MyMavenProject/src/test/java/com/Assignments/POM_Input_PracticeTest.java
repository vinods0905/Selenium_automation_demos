package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class POM_Input_PracticeTest {
	WebDriver driver;
	POM_PracticeTest p1;

	@Test(dataProvider = "loginData")
	public void login(String us, String ps) {
		p1.loginPractice(us, ps);

	}

	@AfterMethod
	public void afterMethod() {
		p1.afterLogin();
	}

	@DataProvider
	public Object[][] loginData() {
		return new Object[][] { new Object[] { "student", "Password123" },
				new Object[] { "incorrectUser", "Password123" }, new Object[] { "student", "incorrectPassword" }, };
	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		p1 = new POM_PracticeTest(driver);


		p1.openSite();
	}

	@AfterTest
	public void afterTest() {
		p1.close();
	}

}
