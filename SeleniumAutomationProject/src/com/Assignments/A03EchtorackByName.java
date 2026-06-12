package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A03EchtorackByName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		WebElement userName = driver.findElement(By.name("txtCustomerID"));
		userName.sendKeys("vinod");
		WebElement password = driver.findElement(By.name("txtPassword"));
		password.sendKeys("1234");
		WebElement login = driver.findElement(By.name("Butsub"));
		// login.sendKeys(Keys.ENTER);
		login.click();

	}

}
