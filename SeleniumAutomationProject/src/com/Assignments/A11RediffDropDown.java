package com.Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/*Rediffdropdown assignment to show the birthday*/

public class A11RediffDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

		WebElement dayDropDownList = driver.findElement(By.cssSelector("select[name^=\"DOB_Day\"]"));
		Select day = new Select(dayDropDownList);

		List<WebElement> daylist = day.getOptions();
		System.out.println("days:" + daylist.size());

		for (WebElement c : daylist) {
			System.out.println(c.getText());

		}
		for (int i = 0; i < daylist.size(); i++) {
			System.out.println(daylist.get(i).getText());
		}

		WebElement monthDropDownList = driver.findElement(By.cssSelector("select[name^=\"DOB_Month\"]"));
		Select month = new Select(monthDropDownList);

		WebElement yearDropDownList = driver.findElement(By.cssSelector("select[name^=\"DOB_Year\"]"));
		Select year = new Select(yearDropDownList);

		day.selectByValue("09");
		month.selectByVisibleText("MAY");
		year.selectByValue("1981");
		System.out.println(day.getFirstSelectedOption().getText() + month.getFirstSelectedOption().getText()
				+ year.getFirstSelectedOption().getText());

	}

}
