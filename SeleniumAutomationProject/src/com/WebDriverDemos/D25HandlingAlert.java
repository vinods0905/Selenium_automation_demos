package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D25HandlingAlert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoqa.com/alerts");
		Alert alt;
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// WebElement clickMeBtn1 = driver.findElement(By.id("alertButton"));
		// js.executeScript("arguments[0].click()", clickMeBtn1);

		js.executeScript("arguments[0].click()", driver.findElement(By.id("alertButton")));
		alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.accept();

		js.executeScript("arguments[0].click()", driver.findElement(By.id("timerAlertButton")));
		Thread.sleep(5000);
		alt = driver.switchTo().alert();
		System.out.println(alt.getText()); // display the message
		alt.accept();// click ok button

		js.executeScript("arguments[0].click()", driver.findElement(By.id("confirmButton")));
		alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.dismiss(); // Click on Cancel button
		System.out.println(driver.findElement(By.id("confirmResult")).getText());

		js.executeScript("arguments[0].click()", driver.findElement(By.id("promtButton")));
		alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.sendKeys("Selva");
		alt.accept();
		System.out.println(driver.findElement(By.id("promptResult")).getText());

		driver.close();

	}

}
