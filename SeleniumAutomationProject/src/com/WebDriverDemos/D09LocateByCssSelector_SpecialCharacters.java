package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D09LocateByCssSelector_SpecialCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		// *-contains
		// WebElement emailId =
		// driver.findElement(By.cssSelector("input[placeholder*=\"address\"]"));
		// emailId.sendKeys("vinod.subramanian@gmail.com");

		// by id

		/*
		 * WebElement emailId = driver.findElement(By.cssSelector("input#email"));
		 * emailId.sendKeys("vinod.subramanian@gmail.com");
		 */

		// by classname

		WebElement emailId = driver.findElement(By.cssSelector("input.inputtext"));
		emailId.sendKeys("vinod.subramanian@gmail.com");

		// $ - Ends With

		WebElement password = driver.findElement(By.cssSelector("input[data-testid$=\"pass\"]"));
		password.sendKeys("1234");

		// ^-Starts With

		WebElement loginBtn = driver.findElement(By.cssSelector("button[id^=\"u_0_5_\"]"));
		loginBtn.click();

	}

}
