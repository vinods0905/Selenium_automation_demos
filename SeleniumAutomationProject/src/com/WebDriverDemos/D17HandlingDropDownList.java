package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class D17HandlingDropDownList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

		WebElement dropDownList = driver.findElement(By.id("country"));

		Select countries = new Select(dropDownList);
		System.out.println("Selected Country: " + countries.getFirstSelectedOption().getText());

		List<WebElement> countryList = countries.getOptions();

		// List is just for display purpose. you cannot perform any operations on this
		// If you want to perform any operation on Dropdown list then use object of
		// select class
		// if you want to perform any operation on list then use object of list.

		System.out.println("Total Countires:" + countryList.size());
		System.out.println("First Country:" + countryList.get(0).getText());

		/*
		 * for (WebElement c : countryList) { System.out.println(c.getText()); }
		 */
		for (int i = 0; i < countryList.size(); i++) {
			System.out.println(i + "." + countryList.get(i).getText());
		}
		// countries.selectByVisibleText("Canada");
		// countries.selectByValue("37");
		countries.selectByIndex(35);
		System.out.println("First Country:" + countries.getFirstSelectedOption().getText());
	}

}
