package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A04EchotrackById {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		WebElement userNamebyId = driver.findElement(By.id("txtCustomerID"));
		userNamebyId.sendKeys("vinod");
		WebElement passwordbyId = driver.findElement(By.id("txtPassword"));
		passwordbyId.sendKeys("1234");
		WebElement loginbyId = driver.findElement(By.id("Butsub"));
		loginbyId.click();

	}

}
