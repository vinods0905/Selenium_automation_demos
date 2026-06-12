package com.Assignments;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A22Tricentis {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://sampleapp.tricentis.com/101/index.php");

		driver.findElement(By.partialLinkText("Auto")).click();

		// Fill all fields on this page
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("make"))).sendKeys("Ford");
		driver.findElement(By.id("engineperformance")).sendKeys("1000");
		driver.findElement(By.id("dateofmanufacture")).sendKeys("09/18/2024");
		WebElement dropdownseat = driver.findElement(By.id("numberofseats"));
		Select seats = new Select(dropdownseat);
		seats.selectByValue("2");
		WebElement dropdownfuel = driver.findElement(By.id("fuel"));
		Select fuels = new Select(dropdownfuel);
		fuels.selectByValue("Petrol");
		driver.findElement(By.id("listprice")).sendKeys("10000");
		driver.findElement(By.id("licenseplatenumber")).sendKeys("Kl-15/20");
		driver.findElement(By.id("annualmileage")).sendKeys("200");

		// Click on Next Button
		WebElement nextButton1 = driver.findElement(By.id("nextenterinsurantdata"));
		nextButton1.click();

		driver.findElement(By.id("firstname")).sendKeys("john");
		driver.findElement(By.id("lastname")).sendKeys("abraham");
		driver.findElement(By.id("birthdate")).sendKeys("01/01/1981");

		WebElement genderM = driver.findElement(By.xpath(
				"/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/form[1]/div[1]/section[2]/div[4]/p[1]/label[1]"));
		genderM.click();

		driver.findElement(By
				.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/form[1]/div[1]/section[2]/div[5]/input[1]"))
				.sendKeys("25 abc");

		WebElement dropdownCountry = driver.findElement(By.id("country"));
		Select countries = new Select(dropdownCountry);
		countries.selectByValue("United Kingdom");

		driver.findElement(By.id("zipcode")).sendKeys("1234");
		driver.findElement(By.id("city")).sendKeys("Cambridge");

		WebElement dropdownOccupation = driver.findElement(By.id("occupation"));
		Select occupations = new Select(dropdownOccupation);
		occupations.selectByValue("Farmer");

		driver.findElement(By.xpath(
				"/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/form[1]/div[1]/section[2]/div[10]/p[1]/label[1]"))
				.click();

		driver.findElement(By.id("website")).sendKeys("https://staragile.melimu.com/login/index.php");
		driver.findElement(By.name("Open")).click();
		Robot rbt = new Robot();
		for (int i = 1; i <= 9; i++) {
			Thread.sleep(1000);
			rbt.keyPress(KeyEvent.VK_TAB);

		}
		Thread.sleep(1000);
		rbt.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		rbt.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		rbt.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		rbt.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		rbt.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		rbt.keyPress(KeyEvent.VK_ENTER);

	}

}
