package com.Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A16RediffMoneySort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose");
		List<WebElement> allRows = driver.findElements(By.xpath("/html[1]/body[1]/div[2]/div[4]/table[1]/tbody[1]/tr"));
		// System.out.println("Total Rows" + allRows.size());

		for (WebElement ar : allRows) {
			System.out.println(ar.getText());
		}

		List<WebElement> currentprices = driver
				.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr/td[4]"));
		/*
		 * double[] cpArray = new double[currentprice.size()];
		 * 
		 * for (int i = 0; i < cpArray.length; i++) { String cp =
		 * currentprice.get(i).getText(); cp = cp.replace(",", ""); cpArray[i] =
		 * Double.parseDouble(cp); System.out.println(cpArray[i]);
		 * 
		 * }
		 */
		double highestPrice = 0.0;
		for (WebElement price : currentprices) {
			double currentPrice = Double.parseDouble(price.getText().replaceAll(",", ""));// converting string to double
			if (currentPrice > highestPrice) {
				highestPrice = currentPrice;
			}
		}

		// Display the highest current price
		System.out.println("\nHighest Current Price: " + highestPrice);

	}

}
