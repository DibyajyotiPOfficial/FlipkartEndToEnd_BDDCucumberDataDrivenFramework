package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	public String excelRead(String sheet, int RowNumber, int CellNumber) throws IOException {
		
		File path = new File("src/test/resources/test data/FlipkartDataToSearch.xlsx");
		FileInputStream file = new FileInputStream(path);
		Workbook wb = new XSSFWorkbook(file);
		Sheet sh = wb.getSheet(sheet);
		Row row = sh.getRow(RowNumber);
		Cell cell = row.getCell(CellNumber);
		return cell.getStringCellValue();
		
	}
	
	public void excelWrite(String sheet, int RowNumber, int CellNumber, String text) throws IOException {
		
		File path1 = new File("src/test/resources/test data/FlipkartDataToSearch.xlsx");
		FileInputStream file = new FileInputStream(path1);
		Workbook wb = new XSSFWorkbook(file);
		Sheet sh = wb.getSheet(sheet);
		Row row = sh.getRow(RowNumber);
		Cell cell = row.createCell(CellNumber);
		cell.setCellValue(text);
		FileOutputStream write = new FileOutputStream(path1);
		wb.write(write);
		
		
	}

}
