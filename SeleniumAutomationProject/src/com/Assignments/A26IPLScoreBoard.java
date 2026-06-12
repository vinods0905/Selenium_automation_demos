package com.Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A26IPLScoreBoard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.iplt20.com/points-table/men/2024");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".points-table")));

		// Locate all team rows in the points table
		List<WebElement> teamRows = driver.findElements(By.xpath(
				"/html[1]/body[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/table[1]/tbody[2]/tr\r\n"));

		System.out.println("Team Standings:");
		for (WebElement row : teamRows) {
			String teamName = row.findElement(By.cssSelector("td.team-name")).getText(); // Get team name
			String matchResults = row.findElement(By.cssSelector("td.results")).getText(); // Get match results
			String wins = row.findElement(By.cssSelector("td.wins")).getText(); // Get number of wins
			String losses = row.findElement(By.cssSelector("td.losses")).getText(); // Get number of losses

			// Format and display the output
			System.out.printf("%s\t%s\t\tN - %s, W - %s, L - %s%n", teamName, matchResults, "2", wins, losses);
		}

	}

}
