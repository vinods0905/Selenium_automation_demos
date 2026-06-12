package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A28Dateselection {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");

		String month = "Jan", day = "5";

		// from city source

		driver.findElement(By.xpath("//*[@id=\"src\"]")).sendKeys("kolh");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[1]/div/div[1]/ul/li[1]/div/text"))
				.click();

		// To city

		driver.findElement(By.xpath("//*[@id=\"dest\"]")).sendKeys("bang");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[3]/div[1]/ul/li[1]/div/text"))
				.click();

		// calendar

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/i")).click();
		// to select the date dynamically

		WebElement nextMonthBtn = driver
				.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/div[2]/div/div/div[1]/div[3]"));
		WebElement expMonth = driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/div[2]/div/div/div[1]/div[2]"));

		while (!expMonth.getText().contains(month))
			nextMonthBtn.click();
		driver.findElement(By.xpath("//span[contains(text(), " + day + ")]")).click();

	}
}
