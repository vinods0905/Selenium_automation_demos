package com.BeforeAfterDemos;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo2 {
	@Test
	public void test2() {
		System.out.println("tes2_demo2");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("before class Demo2");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("after class Demo2");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("before test2");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("after test2");
	}

}
