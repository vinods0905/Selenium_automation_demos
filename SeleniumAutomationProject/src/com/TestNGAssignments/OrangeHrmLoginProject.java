package com.TestNGAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrangeHrmLoginProject {

	WebDriver driver;

	public OrangeHrmLoginProject(WebDriver driver) {

		this.driver = driver;
	}

	public void adminLogin() {

		WebElement userName = driver.findElement(By.xpath("//input[@name=\"username\"]"));
		userName.sendKeys("admin");
		WebElement password = driver.findElement(By.xpath("//input[@name=\"password\"]"));
		password.sendKeys("admin123");

		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		driver.findElement(By.linkText("Admin")).click();
	}

	public void openSite() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

}
