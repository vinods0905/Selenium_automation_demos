package com.Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class A25SubMenusguru99 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions act = new Actions(driver);
		WebElement rightClick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		act.moveToElement(rightClick).contextClick().perform();

		List<WebElement> subMenuItems = driver.findElements(By.cssSelector(".context-menu-item"));

		System.out.println("Sub Menu Items:");

		// Print each submenu item text
		for (WebElement item : subMenuItems) {
			System.out.println(item.getText());
		}

	}

}
