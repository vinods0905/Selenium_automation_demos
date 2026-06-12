package com.MyTests;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ReadDataFromExcelProject {

	String fPath = "ExcelFiles\\LoginData.xlsx";
	File file;
	FileInputStream fis;
	XSSFWorkbook wb;

	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	static int totalRows;

	public static void main(String[] args) throws IOException {
		// creating the object of the class

		ReadDataFromExcel r1 = new ReadDataFromExcel();

		// basically ur storing the return data from r1.getLoginData() as two
		// dimensional and printing the same data in the main method
		String[][] lData = r1.getLoginData();
		for (int i = 0; i < totalRows; i++) {
			for (int j = 0; j < 2; j++) {
				System.out.println(lData[i][j]);

			}

		}

	}

//TestNg will locate the getLoginData by annotation @DataProvider
	@DataProvider
	public String[][] getLoginData() throws IOException {
		file = new File(fPath);
		fis = new FileInputStream(file);
		wb = new XSSFWorkbook(fis);
		sheet = wb.getSheetAt(0);

		totalRows = sheet.getPhysicalNumberOfRows();
		// if you want to return the systemprint to main method it should be returned
		// for returning it should be stored in a two dimensional array

		String[][] data = new String[totalRows][2];

		for (int i = 0; i < totalRows; i++) {
			for (int j = 0; j < 2; j++) {
				// convert this into two dimensional array
				// System.out.println(sheet.getRow(i).getCell(j).getStringCellValue());
				data[i][j] = sheet.getRow(i).getCell(j).getStringCellValue();
			}
		}
		// since its returning the data the method should not be void so convert the
		// method from void string[][]
		return data;

	}

}
