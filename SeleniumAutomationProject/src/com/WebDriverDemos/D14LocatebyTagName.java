package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D14LocatebyTagName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total links:" + links.size());
		// System.out.println(links.get(0).getText());// to get the first element

		/*
		 * List<String>students = new ArrayList<>(); students.add("aaa");
		 * students.add("Bbb");
		 * 
		 * //students.get(0) --> Will give you first element
		 * 
		 * for(String s : students) System.out.println(s);
		 */

		/*
		 * for (int i = 0; i < links.size(); i++)
		 * System.out.println(links.get(i).getText());
		 */

		for (WebElement l : links)
			System.out.println(l.getText());

		driver.close();
	}

}
