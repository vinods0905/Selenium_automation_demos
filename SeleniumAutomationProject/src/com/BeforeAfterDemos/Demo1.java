package com.BeforeAfterDemos;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo1 {
	@Test
	public void test1() {
		System.out.println("tes1_demo1");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("Before class Demo1");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After class demo1");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("before test");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("after test");
	}

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before suite");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("after suite");
	}

}
