package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A20OrangeHRMDisplay {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login ");

		WebElement userName = driver.findElement(By.xpath("//input[@name=\"username\"]"));
		userName.sendKeys("admin");
		WebElement password = driver.findElement(By.xpath("//input[@name=\"password\"]"));
		password.sendKeys("admin123");

		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

		// String url = driver.getCurrentUrl();
		// System.out.println(url);

		if (driver.getCurrentUrl().contains("dashboard")) {

			System.out.println("logged in successfully");
			driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath(
					"/html[1]/body[1]/div[1]/div[1]/div[1]/header[1]/div[1]/div[3]/ul[1]/li[1]/ul[1]/li[4]/a[1]"))
					.click();

		} else {
			System.out.println("not logged in successfully");
		}

	}

}
