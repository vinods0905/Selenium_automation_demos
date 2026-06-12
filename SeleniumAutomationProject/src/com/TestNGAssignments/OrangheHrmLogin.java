package com.TestNGAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrangheHrmLogin {
	WebDriver driver;

	public OrangheHrmLogin(WebDriver driver) {

		this.driver = driver;
	}

	public void createUser(String fn, String mn, String ln, String un, String ps) {

		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys(fn);
		driver.findElement(By.xpath("//input[@name=\"middleName\"]")).sendKeys(mn);
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys(ln);
		driver.findElement(
				By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span"))
				.click();
		driver.findElement(
				By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span"))
				.sendKeys(un);
		driver.findElement(By.xpath(
				"//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/div[2]/input"))
				.sendKeys(ps);
		driver.findElement(By.xpath(
				"//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input"))
				.sendKeys(ps);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).submit();
		driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i")).click();

		driver.findElement(
				By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/header[1]/div[1]/div[3]/ul[1]/li[1]/ul[1]/li[4]/a[1]"))
				.click();

	}

	public void adminLogin() {

		WebElement userName = driver.findElement(By.xpath("//input[@name=\"username\"]"));
		userName.sendKeys("admin");
		WebElement password = driver.findElement(By.xpath("//input[@name=\"password\"]"));
		password.sendKeys("admin123");

		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		driver.findElement(By.linkText("PIM")).click();
	}

	public void openSite() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

}
