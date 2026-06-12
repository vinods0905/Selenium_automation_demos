package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D21Synchronization_ExplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://www.redbus.in/");

		// from city source

		driver.findElement(By.xpath("//*[@id=\"src\"]")).sendKeys("kolh");
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[1]/div/div[1]/ul/li[1]/div/text"))).click();

		// To city

		driver.findElement(By.xpath("//*[@id=\"dest\"]")).sendKeys("bang");
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[3]/div[1]/ul/li[1]"))).click();

		// calendar

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/i")).click();

		// date

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/div[2]/div/div/div[3]/div[7]/span/div[1]/span"))
				.click();

		// searchbus

		driver.findElement(By.xpath("//*[@id=\"search_button\"]")).click();

		// Result
		WebElement travels = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@id=\"8331995\"]/div/div[1]/div[1]/div[1]/div[1]")));

		System.out.println(travels.getText());
		driver.close();

	}

}
