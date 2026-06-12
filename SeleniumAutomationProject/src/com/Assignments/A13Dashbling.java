package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A13Dashbling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://dash.bling-center.com/platform/signIn.html ");
		driver.findElement(By.xpath("//p[normalize-space()='Forgot Password?']")).click();
		WebElement emailId = driver
				.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/input[1]"));
		emailId.sendKeys("ankushvankore@gmail.com");
		WebElement resetPasswordButton = driver
				.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/button[2]/p[1]"));
		resetPasswordButton.click();
		WebElement messageElement = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/p[3]")));
		System.out.println(messageElement.getText());
		driver.close();

	}

}
