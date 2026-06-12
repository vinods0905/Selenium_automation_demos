package com.TestNGAssignments;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class POM_OrangaeHRM {
	WebDriver driver;
	OrangheHrmLogin h1;
	String fpath = "ExcelFiles\\OHRMAssignment_Data.xlsx";
	File file;
	FileInputStream fis;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;

	@Test(dataProvider = "getLoginDeatails")
	public void getUserDeatils(String fn, String mn, String ln, String un, String ps) {
		h1.createUser(fn, mn, ln, un, ps);
	}

	@AfterMethod
	public void afterMethod() {
	}

	@DataProvider
	public Object[][] getLoginDeatails() {
		int totalRows = sheet.getPhysicalNumberOfRows();
		String[][] loginData = new String[totalRows - 1][2];

		for (int i = 0; i < totalRows - 1; i++) {
			for (int j = 0; j < 6; j++) {
				loginData[i][j] = sheet.getRow(i + 1).getCell(j + 1).getStringCellValue();
			}
		}
		return loginData;
	}

	@BeforeTest
	public void beforeTest() throws IOException {

		ChromeOptions opt = new ChromeOptions();
		opt.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking", "enable-automation"));
		driver = new ChromeDriver(opt);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		h1 = new OrangheHrmLogin(driver);
		h1.openSite();
		h1.adminLogin();

		file = new File(fpath);
		fis = new FileInputStream(file);
		wb = new XSSFWorkbook(fis);
		sheet = wb.getSheet("OHRMAssignment_Data");
	}

	@AfterTest
	public void afterTest() throws IOException {
		wb.close();
		fis.close();
		driver.close();

	}

}
