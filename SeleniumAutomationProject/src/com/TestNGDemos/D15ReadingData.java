package com.TestNGDemos;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D15ReadingData {
	String fpath = "ExcelFiles\\LoginData.xlsx";
	File file;
	FileInputStream fis;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;

	// @Test this test is not there we have disabled the test
	public void getData() {
		row = sheet.getRow(0);
		cell = row.getCell(0);

		System.out.println(cell.getStringCellValue());
		// if you want to get numeric value cell.getnumericcellvalue()
		System.out.println(sheet.getRow(0).getCell(0).getStringCellValue());
		System.out.println(sheet.getRow(0).getCell(1).getStringCellValue());
		System.out.println(sheet.getRow(0).getCell(2).getStringCellValue());

	}

	@Test
	public void getAllData() {
		// method for calculating total number of rows
		// outer loop for rows and inner loop for cells

		int totalRows = sheet.getPhysicalNumberOfRows();
		int totalCells = sheet.getRow(0).getPhysicalNumberOfCells();

		for (int i = 0; i < totalRows; i++) {
			row = sheet.getRow(i);

			for (int j = 0; j < totalCells; j++) {
				cell = row.getCell(j);
				System.out.println(cell.getStringCellValue());
			}
			System.out.println();

		}

	}

	@BeforeTest
	public void beforeTest() throws IOException {
		file = new File(fpath);
		fis = new FileInputStream(file);
		wb = new XSSFWorkbook(fis);
		// while reading the data from workbook pass the fileInputstream object
		// Because we are not supposed to create the workbook
		// rather we are reading the workbook already present
		sheet = wb.getSheet("LoginData");
		// Why getSheet()? because we are not supposed to create the sheet
		// rather we are going to read the sheet

	}

	@AfterTest
	public void afterTest() throws IOException {
		wb.close();
		fis.close();
	}

}
