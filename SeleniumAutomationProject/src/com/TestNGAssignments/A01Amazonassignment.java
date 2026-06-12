package com.TestNGAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class A01Amazonassignment {
	WebDriver driver;

	@BeforeTest
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Before Test");
	}

	@Test(priority = 1)
	public void clickSell() {
		driver.findElement(By.linkText("Sell")).click();

	}

	@Test(priority = 2)
	public void clickBestSellers() {
		driver.findElement(By.linkText("Best Sellers")).click();

	}

	@Test(priority = 3)
	public void clickMobiles() {
		driver.findElement(By.linkText("Mobiles")).click();

	}

	@Test(priority = 4)
	public void clickElectronics() {
		driver.findElement(By.linkText("Electronics")).click();

	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("\t Before Method");
		driver.get("https://www.amazon.in/");
		System.out.println("\t\tTitle: " + driver.getTitle());
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("\t After Method");
		System.out.println("\t\tTitle: " + driver.getTitle());
	}

	@AfterTest
	public void closeBrowser() {
		driver.close();
	}

}
