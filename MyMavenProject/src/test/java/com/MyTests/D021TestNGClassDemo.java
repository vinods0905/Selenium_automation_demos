package com.MyTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class D021TestNGClassDemo {
	@Test
	public void f() {
		System.out.println("second test");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("second before method");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("second after method");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("second before class");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("second after class");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("second after test");
	}

}
