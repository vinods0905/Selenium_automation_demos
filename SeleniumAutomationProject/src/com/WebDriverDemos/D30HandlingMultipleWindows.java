package com.WebDriverDemos;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D30HandlingMultipleWindows {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.online.citibank.co.in/");
		driver.findElement(By.xpath("//a[@class='newclose']")).click();
		driver.findElement(By.xpath("//a[@class='newclose2']")).click();
		driver.findElement(By
				.xpath("/html[1]/body[1]/div[3]/div[2]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/a[2]/span[2]"))
				.click();
		System.out.println("title" + driver.getTitle());
		Set<String> windows = driver.getWindowHandles();// inorder to read the elements of the set we have to use
														// iterator
		// we are creating an object windows of type set which contain strings
		System.out.println(windows);
		Iterator<String> itr = windows.iterator();
		String win1 = itr.next();// Read 1st element
		String win2 = itr.next();// Read 2nd element

		System.out.println(win1);
		System.out.println(win2);

		// swithching to 2nd window

		driver.switchTo().window(win2);
		System.out.println("Title: " + driver.getTitle());
		driver.findElement(By.linkText("Continue")).click();
		Thread.sleep(2000);
		driver.switchTo().window(win1);
		driver.findElement(By.linkText("CONTACT US")).click();
		Thread.sleep(2000);

		driver.quit(); // driver.quit() will close all the windows

	}

}
