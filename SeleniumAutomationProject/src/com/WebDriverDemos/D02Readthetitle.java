package com.WebDriverDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D02Readthetitle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String expTitle = "Google";
		String actTitle;

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		actTitle = driver.getTitle();
		System.out.println("title of this page" + " " + actTitle);
		if (expTitle.equals(actTitle))
			System.out.println("Opened Google \n Test Case Pass");
		else
			System.out.println("Not Opened Google \n Test case fail");
		driver.close();

	}
}
