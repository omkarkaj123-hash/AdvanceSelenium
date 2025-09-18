package AdvanceSelnium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadAllExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fi= new FileInputStream("./src\\test\\resources\\prop.properties");
		Properties prop= new Properties();
		prop.load(fi);
		
		String URL=prop.getProperty("url");
		
		
		FileInputStream excel=new FileInputStream("./src\\test\\resources\\Test_Cases_Batch2.xlsx");
		Workbook wb=WorkbookFactory.create(excel);
		Sheet sh = wb.getSheet("SOC_P76_Sandboxing");
		
		int rowcount = sh.getLastRowNum();
		
		for (int i=1; i<=rowcount; i++)
		{
			String TestCase = sh.getRow(i).getCell(1).getStringCellValue();
			String Precondition = sh.getRow(i).getCell(2).getStringCellValue();
			
				System.out.println(TestCase+"= "+Precondition);
			}
		System.out.println(sh.getRow(1).getCell(6).getStringCellValue());

		
		}
	}

	


