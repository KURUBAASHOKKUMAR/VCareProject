package com.crm.Vcare.GanaricLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.model.WorkbookRecordList;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * this is a generic class
 */
public class FileUtility {
	public String readDataFromProperty(String key) throws IOException {
		FileInputStream file= new FileInputStream(IpathConstants.propertypath);
		Properties p = new Properties();
		p.load(file);
		String value = p.getProperty(key);
		return value;
	}

	public String readDataFromExcelStringValue(String sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream(IpathConstants.excelPath);
		Workbook wk= WorkbookFactory.create(fis);
		String data = wk.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	
	public double readDataFromExcelinumericValue(String sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream(IpathConstants.excelPath);
		Workbook wk= WorkbookFactory.create(fis);
		double data = wk.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
		return data;
	}  

}
