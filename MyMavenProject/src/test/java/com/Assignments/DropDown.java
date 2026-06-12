package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DropDown {
	WebDriver driver;

	@Test
	public void dropDown() {
		WebElement dayDropDownList = driver.findElement(By.cssSelector("select[name^=\"DOB_Day\"]"));
		Select day = new Select(dayDropDownList);

		WebElement monthDropDownList = driver.findElement(By.cssSelector("select[name^=\"DOB_Month\"]"));
		Select month = new Select(monthDropDownList);

		WebElement yearDropDownList = driver.findElement(By.cssSelector("select[name^=\"DOB_Year\"]"));
		Select year = new Select(yearDropDownList);

		day.selectByValue("09");
		month.selectByVisibleText("MAY");
		year.selectByValue("1981");
		System.out.println(day.getFirstSelectedOption().getText() + month.getFirstSelectedOption().getText()
				+ year.getFirstSelectedOption().getText());
	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}

	@AfterTest
	public void afterTest() {
		// driver.close();
	}

}
