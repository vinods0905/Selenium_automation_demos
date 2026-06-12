package com.WebDriverDemos;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D24HandlingTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose");
		// List<WebElement> headers =
		// driver.findElements(By.xpath("/html/body/div[2]/div[4]/table/thead/tr/th"));
		List<WebElement> headers = driver.findElements(By.tagName("th"));
		for (WebElement h : headers) {
			System.out.println(h.getText());
		}
		List<WebElement> allRows = driver.findElements(By.xpath("/html[1]/body[1]/div[2]/div[4]/table[1]/tbody[1]/tr"));
		System.out.println("Total Rows" + allRows.size());
		Random rnd = new Random();
		int n = rnd.nextInt(allRows.size());
		System.out.println(rnd.getClass());
		System.out.println(n);

		System.out.println(allRows.get(n).getText());
		// 2nd method
		System.out.println(
				driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[4]/table[1]/tbody[1]/tr[" + (n + 1) + "]"))
						.getText());

		driver.close();

	}

}
