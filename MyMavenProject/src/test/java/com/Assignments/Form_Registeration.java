package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Form_Registeration {
	WebDriver driver;

	@Test
	public void f() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;

		driver.findElement(By.id("firstName")).sendKeys("john");
		driver.findElement(By.id("lastName")).sendKeys("patrick");
		driver.findElement(By.id("userEmail")).sendKeys("j@gmail.com");
		// driver.findElement(By.id("gender-radio-1")).click();
		js.executeScript("arguments[0].click()", driver.findElement(By.id("gender-radio-1")));
		driver.findElement(By.id("userNumber")).sendKeys("1234567890");
		driver.findElement(By.id("dateOfBirthInput")).sendKeys(Keys.CONTROL + "A");
		driver.findElement(By.id("dateOfBirthInput")).sendKeys("09 Aug 2001");
		driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[2]/div[2]/div[5]"))
				.click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"subjectsInput\"]")).sendKeys("H");
		js.executeScript("window.scrollBy(0, 500)", "");

		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"react-select-2-option-0\"]")).click();
		js.executeScript("arguments[0].click()", driver.findElement(By.id("hobbies-checkbox-1")));
		driver.findElement(By.id("uploadPicture"))
				.sendKeys("D:\\vinod_s\\Courses\\Automation_testing_starAgile\\webdriver\\assignment.docx");
		driver.findElement(By.id("currentAddress")).sendKeys("tvm");

		driver.findElement(By.xpath("//*[@id=\"state\"]/div/div[2]/div")).click();

		driver.findElement(By.xpath("//*[@id=\"react-select-3-option-2\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"stateCity-wrapper\"]/div[3]")).click();
		driver.findElement(By.xpath("//*[@id=\"react-select-4-option-0\"]")).click();
		driver.findElement(By.id("submit")).submit();

	}

	@BeforeTest
	public void beforeTest() {
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--disable-notifications");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/automation-practice-form");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 800)", "");

	}

	@AfterTest
	public void afterTest() {
	}

}
