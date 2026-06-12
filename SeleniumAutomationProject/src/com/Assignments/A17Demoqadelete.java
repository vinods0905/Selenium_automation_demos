package com.Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A17Demoqadelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://demoqa.com/webtables");
		List<WebElement> headers = driver.findElements(
				By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[2]/div[3]/div[1]/div[1]/div"));
		System.out.println("Header Columns:");
		for (WebElement header : headers) {
			System.out.println(header.getText());
		}

		// add button

		WebElement addButton = driver.findElement(By.id("addNewRecordButton"));
		addButton.click();

		driver.findElement(By.id("firstName")).sendKeys("ankush");
		driver.findElement(By.id("lastName")).sendKeys("vankore");
		driver.findElement(By.id("userEmail")).sendKeys("ankush@gmail.com");
		driver.findElement(By.id("age")).sendKeys("45");
		driver.findElement(By.id("salary")).sendKeys("1000");
		driver.findElement(By.id("department")).sendKeys("geography");
		driver.findElement(By.id("submit")).click();

		driver.findElement(By.id("searchBox")).sendKeys("ankush");

		List<WebElement> firstNames = driver
				.findElements(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/div[3]/div[1]/div[2]/div"));
		int i;

		for (i = 0; i < firstNames.size(); i++) {
			System.out.println(firstNames.get(i).getText());
			if (firstNames.get(i).getText().equals("ankush"))
				break;
		}
		WebElement deletebutton = driver.findElement(By.xpath(
				"/html/body/div[2]/div/div/div/div[2]/div[2]/div[3]/div[1]/div[2]/div[4]/div/div[7]/div/span[2]"));
		deletebutton.click();

		// driver.close();
	}

}
