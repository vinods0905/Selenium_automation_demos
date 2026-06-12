package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A12Redifffilling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

		WebElement fullName = driver.findElement(By.cssSelector("input[name^=name]"));
		fullName.sendKeys("vinod");

		WebElement rediffId = driver.findElement(By.cssSelector("input[name^=login]"));
		rediffId.sendKeys("vinod");

		driver.findElement(By.xpath("//input[@type=\"button\"]")).click();

		Thread.sleep(2000);

		/*
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By .xpath(
		 * "/html[1]/body[1]/center[1]/form[1]/div[1]/table[2]/tbody[1]/tr[5]/td[3]/div[1]/font[1]/b[1]"
		 * ))); Thread.sleep(5000); WebElement messageElement =
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By .xpath(
		 * "/html[1]/body[1]/center[1]/form[1]/div[1]/table[2]/tbody[1]/tr[5]/td[3]/div[1]/font[1]/b[1]"
		 * )));
		 */
		System.out.println("Message: " + driver
				.findElement(By.xpath(
						"/html[1]/body[1]/center[1]/form[1]/div[1]/table[2]/tbody[1]/tr[5]/td[3]/div[1]/font[1]/b[1]"))
				.getText());
		driver.close();
	}

}
