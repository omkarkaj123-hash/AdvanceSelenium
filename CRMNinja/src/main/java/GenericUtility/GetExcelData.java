package GenericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetExcelData {
	
	public String getexceldata(String sheetname, int row, int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis= new FileInputStream("./src\\test\\resources\\Test_Cases_Batch2.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		String value=sh.getRow(row).getCell(cell).getStringCellValue();
		wb.close();
		return value;
		
	}
	
	
	public int getlastrow(String sheetname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis= new FileInputStream("./src\\test\\resources\\Test_Cases_Batch2.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		int rowcount=sh.getLastRowNum();
		wb.close();
		return rowcount;
		
	}

}
