package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClickSpecificLink {
	WebDriver driver;

	@Test
	public void clickElement() {
		driver.findElement(By.linkText("Sell")).click();
		System.out.println("title of the clicked element:" + "  " + driver.getTitle());
	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		System.out.println("Title of the webpage" + "   " + driver.getTitle());
	}

	@AfterTest
	public void afterTest() {

		driver.close();
	}

}
