package com.dmartready.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
 public String readdataFromExcelFile(String sheetName,int rCount,int cCount) throws EncryptedDocumentException, IOException {
	 FileInputStream fis=new FileInputStream("G:\\Notes\\DDT\\GeneralStore_TestData.xlsx");
	 Workbook wb = WorkbookFactory.create(fis);
	String data = wb.getSheet(sheetName).getRow(rCount).getCell(cCount).getStringCellValue();
	 return data;
 }
}