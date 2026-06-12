package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A21HandlingFileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demo.guru99.com/test/upload/");
		driver.findElement(By.id("uploadfile_0"))
				.sendKeys("D:\\vinod_s\\Courses\\Automation_testing_starAgile\\webdriver\\Notes.docx");

		WebElement checkBox = driver.findElement(By.id("terms"));
		if (!checkBox.isSelected()) {
			checkBox.click();
		}
		driver.findElement(By.id("submitbutton")).click();
		System.out.println(driver
				.findElement(By
						.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[2]/form[1]/ul[1]/li[1]/div[2]/h3[1]/center"))
				.getText());

		driver.close();

	}

}
