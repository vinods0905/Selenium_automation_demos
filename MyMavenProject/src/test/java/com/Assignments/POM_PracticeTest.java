package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_PracticeTest {

	WebDriver driver;
	@FindBy(id = "username")
	WebElement userName;// initializing

	@FindBy(id = "password")
	WebElement password;//

	@FindBy(id = "submit")
	WebElement signInBtn;//

	public POM_PracticeTest(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void loginPractice(String un, String ps) {
		userName.clear();
		userName.sendKeys(un);
		password.clear();
		password.sendKeys(ps);
		signInBtn.click();
	}

	public void afterLogin() {
		if (driver.getCurrentUrl().contains("successfully")) {
			System.out.println("Login pass");
			driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();
		} else {
			System.out.println(driver.findElement(By.id("error")).getText());
		}

	}

	public void openSite() {
		driver.get("https://practicetestautomation.com/practice-test-login/");

	}

	public void close() {
		driver.close();
	}

}
