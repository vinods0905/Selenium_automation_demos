package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A05PrintErromessageFacebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailId = driver.findElement(By.name("email"));
		emailId.sendKeys("vinod.subramanian@gmail.com");
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("1234");
		WebElement loginBtn = driver.findElement(By.name("login"));
		loginBtn.click();
		// System.out.println(driver.findElement(By.className("_akzt")).getText());
		System.out.println(driver.findElement(By.cssSelector("span._akzt")).getText());

	}

}
