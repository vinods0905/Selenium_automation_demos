package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A01FacebookLoginByClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailId = driver.findElement(By.className("inputtext"));
		emailId.sendKeys("vinod.subramanian@gmail.com");
		WebElement password = driver.findElement(By.className("_9npi"));
		password.sendKeys("1234");
		WebElement login = driver.findElement(By.className("_42ft"));
		login.click();

	}

}
