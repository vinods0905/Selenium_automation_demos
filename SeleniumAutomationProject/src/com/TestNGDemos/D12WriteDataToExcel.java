package com.TestNGDemos;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D12WriteDataToExcel {
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;// xssf=XML spreadsheet format hssf=horrible spreadsheet format
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;

	@Test
	public void f() {
		row = sheet.createRow(0); // create 1st row
		cell = row.createCell(0);// crate 1st cell
		// without creating the row and cell we wont be able to add the data.
		cell.setCellValue("hello"); // we are adding virually to the cell

	}

	@BeforeTest
	public void beforeTest() throws FileNotFoundException {
		// configuring the object
		file = new File("MyFirstExcelFile.xlsx");
		fos = new FileOutputStream(file);
		wb = new XSSFWorkbook();
		sheet = wb.createSheet("FirstSheet");
	}

	@AfterTest
	public void afterTest() throws IOException {

		wb.write(fos); // will write the data to the file
		System.out.println("data added in the file");
		wb.close();
		fos.close();
	}

}
