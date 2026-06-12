package com.Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screenshot {
	WebDriver driver;

	@Test
	public void takeScreenshot() throws IOException {
		File screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screenShot, new File("D:\\vinod_s\\Courses\\Automation_testing_starAgile\\webdriver\\"
				+ "Vinod_subramanian_SeleniumDemos\\MyMavenProject\\screenshot\\bike.png"));
		// screenshot is stored in the object screenShot
		System.out.println("Screenshot taken");

	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.harley-davidson.com/in/en/index.html");
	}

	@AfterTest
	public void afterTest() {
		driver.close();
	}

}
