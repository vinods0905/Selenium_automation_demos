package com.Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A08EchoEchoCheckBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://echoecho.com/htmlforms09.htm");
		List<WebElement> products = driver.findElements(By.xpath(
				"/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td/input"));

		for (WebElement pr : products) {

			System.out.println("before");
			System.out.println(pr.getAttribute("value") + "Selected:" + pr.isSelected());
			System.out.println(pr.getAttribute("value") + "visible:" + pr.isDisplayed());
			System.out.println(pr.getAttribute("value") + "Enabled : " + pr.isEnabled());

			// if(checkBox.isSelected()==false)
			if (!pr.isSelected()) {
				pr.click();
			}

			System.out.println("After");
			System.out.println(pr.getAttribute("value") + "Selected" + pr.isSelected());
			System.out.println(pr.getAttribute("value") + "visible:" + pr.isDisplayed());
			System.out.println(pr.getAttribute("value") + "Enabled : " + pr.isEnabled());

			driver.close();

		}
	}

}
