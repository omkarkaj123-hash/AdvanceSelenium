package AdvanceSelnium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import GenericUtility.GetPropertyData;

public class Demo {

	public static void main(String[] args) throws IOException, ParseException {
		
		GetPropertyData obj=new GetPropertyData();
		System.out.println(obj.getpropdata("url"));
		System.out.println();
		System.out.println();
		
		
		FileInputStream fisprop=new FileInputStream("./src\\test\\resources\\prop.properties");
		Properties prop=new Properties();
		prop.load(fisprop);
		String URL = prop.get("url").toString();
		System.out.println(URL);
		
		
		FileInputStream fisexcel= new FileInputStream("./src\\test\\resources\\Test_Cases_Batch2.xlsx");
		Workbook wb=WorkbookFactory.create(fisexcel);
		org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("SOC_P74_Audit Trail");
		Row row = sh.getRow(0);
		Cell cell = row.getCell(1);
		String val=cell.getStringCellValue();
		System.out.println(val);
		
		System.out.println();
		System.out.println();
		//wb.close();
		
		int lastrow = sh.getLastRowNum();
		for(int i=1;i<=lastrow;i++)
		{
			System.out.println(sh.getRow(i).getCell(1).getStringCellValue());
		}
		wb.close();
		
		FileReader fisjson=new FileReader("./src\\test\\resources\\JS.JSON");
		JSONParser js=new JSONParser();
		Object js1 = js.parse(fisjson);
		JSONObject js2 = (JSONObject)js1;
		String JSONURL = js2.get("url").toString();
		System.out.println(JSONURL);

	}

}
