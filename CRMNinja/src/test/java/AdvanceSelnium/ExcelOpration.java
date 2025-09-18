package AdvanceSelnium;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelOpration {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
	//Read Excel	
	FileInputStream file=new FileInputStream("./src\\test\\resources\\Credentials.xlsx");
	Workbook wb= WorkbookFactory.create(file);
	Sheet sh = wb.getSheet("SOC");
	Row rw = sh.getRow(1);
	Cell cell = rw.getCell(1);
	String value=cell.getStringCellValue();
	System.out.println(value);
	wb.close();
	
	//Read Properties file
	FileInputStream file1=new FileInputStream("./src\\test\\resources\\prop.properties");
	Properties pr=new Properties();
	pr.load(file1);
	String URL = pr.getProperty("url");
	System.out.println(URL);

	}

}
