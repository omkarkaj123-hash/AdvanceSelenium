package AdvanceSelnium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadJSON {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		
		JSONParser js=new JSONParser();
		//FileInputStream fis= new FileInputStream("./src\\test\\resources\\JS.JSON");
		FileReader fis=new FileReader("./src\\test\\resources\\JS.JSON");
		Object obj = js.parse(fis);
		
		JSONObject jsb = (JSONObject)obj;
		
		String Browser = jsb.get("browser").toString();
		
		System.out.println(jsb.get("browser"));
		System.out.println(Browser);

	}

}
