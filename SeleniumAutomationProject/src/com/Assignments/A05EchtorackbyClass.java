package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A05EchtorackbyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f\"");

		WebElement userNamebyClass = driver.findElement(By.className("form-control"));
		userNamebyClass.sendKeys("vinod");
		WebElement passwordbyClass = driver.findElement(By.name("txtPassword"));
		passwordbyClass.sendKeys("1234");
		WebElement loginbyClass = driver.findElement(By.className("btn"));
		// loginbyClass.sendKeys(Keys.ENTER);
		loginbyClass.click();
		WebElement errMsg = driver.findElement(By.id("lblMsg"));
		String text = errMsg.getText();
		System.out.println("Error message:" + " " + text);

	}

}
