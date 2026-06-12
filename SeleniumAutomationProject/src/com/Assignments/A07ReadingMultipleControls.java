package com.Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A07ReadingMultipleControls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/");
		List<WebElement> textBoxes = driver.findElements(By.cssSelector("input[class=\"form-control\"]"));
		textBoxes.get(0).sendKeys("vinod");
		textBoxes.get(1).sendKeys("1234");
		driver.findElement(By.xpath("//*[@id=\"Butsub\"]")).click();
		System.out.println("Error Message:" + driver.findElement(By.xpath("//*[@id=\"lblMsg\"]")).getText());

	}

}
