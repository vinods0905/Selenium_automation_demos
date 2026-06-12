package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class A06EchotrackXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/");
		driver.findElement(
				By.xpath("html/body/div/div/div[2]/div/div[2]/div/div/div/div/form/fieldset/div[2]/fieldset/input[1]"))
				.sendKeys("vinod");
		driver.findElement(By.xpath("//fieldset[@class=\"fieldset input-group-vertical\"]/input[2]")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		System.out.println(driver.findElement(By.xpath("//div[@class=\"errorContainer\"]/span")).getText());

	}

}
