package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class A27DemoQASelectState {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.xpath("//*[@id=\"state\"]/div[1]/div[1]")).click();
		driver.findElement(By.xpath("//*[@id=\"react-select-3-option-0\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"city\"]/div/div[1]/div[1]")).click();
		driver.findElement(By.xpath("//*[@id=\"react-select-4-option-0\"]")).click();

	}

}
