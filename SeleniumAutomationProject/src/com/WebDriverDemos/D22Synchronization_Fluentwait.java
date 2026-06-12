package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class D22Synchronization_Fluentwait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.redbus.in/");

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);

		// from city source

		driver.findElement(By.xpath("//*[@id=\"src\"]")).sendKeys("kolh");
		wait.withTimeout(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class)
				.pollingEvery(Duration.ofMillis(1))
				.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[1]/div/div[1]/ul/li[1]/div/text")))
				.click();

		// driver.findElement(By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[1]/div/div[1]/ul/li[1]/div/text"))
		// .click();

		// To city

		driver.findElement(By.xpath("//*[@id=\"dest\"]")).sendKeys("bang");

		wait.withTimeout(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class)
				.pollingEvery(Duration.ofMillis(1)).until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//*[@id=\"autoSuggestContainer\"]/div/div/div[3]/div[1]/ul/li[1]/div/text")))
				.click();

		// calendar

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/i")).click();

		// date

		driver.findElement(By.xpath("//*[@id=\"onwardCal\"]/div/div[2]/div/div/div[3]/div[7]/span/div[1]/span"))
				.click();

		// searchbus

		driver.findElement(By.xpath("//*[@id=\"search_button\"]")).click();

		// Result

		WebElement travels = wait.withTimeout(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class)
				.pollingEvery(Duration.ofMillis(1)).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//*[@id=\"8331995\"]/div/div[1]/div[1]/div[1]/div[1]")));
		System.out.println(travels.getText());

		driver.close();

	}

}
