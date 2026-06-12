package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D20Synchronization_Implicitwait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

		driver.get("https://www.redbus.in/");

		// from city source

		driver.findElement(By.xpath("//*[@id=\"src\"]")).sendKeys("kolh");

		driver.findElement(By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[1]/div/div[1]/ul/li[1]/div/text"))
				.click();

		// To city

		driver.findElement(By.xpath("//*[@id=\"dest\"]")).sendKeys("bang");

		driver.findElement(By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[3]/div[1]/ul/li[1]/div/text"))
				.click();

		// calendar

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/i")).click();

		// date

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/div[2]/div/div/div[3]/div[7]/span/div[1]/span"))
				.click();

		// searchbus

		driver.findElement(By.xpath("//*[@id=\"search_button\"]")).click();

		// Result
		System.out.println(
				driver.findElement(By.xpath("//*[@id=\"8331995\"]/div/div[1]/div[1]/div[1]/div[1]")).getText());
		driver.close();

	}

}
