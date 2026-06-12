package com.TestNGDemos;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
//page object model

public class D11POM_Client {
	WebDriver driver;
	RediffLogin r1;

	@Test(dataProvider = "getuserName")
	public void testLogin(String un) throws InterruptedException {
		r1.setUserName(un);
		r1.clickOnSignInBtn();
		r1.hadleAlert();
	}

	@DataProvider
	public Object[][] getuserName() {
		return new Object[][] { new Object[] { "admin" }, new Object[] { "vinod" }, new Object[] { "selva" },
				new Object[] { "admin" }, };
	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		r1 = new RediffLogin(driver);// when we create an object it will call the constructor,with the help of the
										// constructor will pass the above weddriver object driver to the constructor in
										// the other class and from there it will be passed to the webdriver driver
										// object of the other class
		r1.opensite();
	}

	@AfterTest
	public void afterTest() {
		r1.tearDown();
	}

}
