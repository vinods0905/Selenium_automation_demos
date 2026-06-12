package com.WebDriverDemos;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D04LaunchingDifferentBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = null;
		Scanner scn = new Scanner(System.in);
		int ch;
		System.out.print("Select your browser \n 1.Chrome \n 2.Edge \n Enter choice");
		ch = scn.nextInt();

		switch (ch) {
		case 1:
			driver = new ChromeDriver();
			break;
		case 2:
			driver = new EdgeDriver();
			break;

		}
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String title = driver.getTitle();
		System.out.println("Title" + " " + title);
		String pageSource = driver.getPageSource();
		System.out.println("page source is" + " " + pageSource);

		driver.close();

	}

}
