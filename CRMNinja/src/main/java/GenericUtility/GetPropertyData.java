package GenericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class GetPropertyData {
	
	public String getpropdata(String val) throws IOException {
	FileInputStream fis=new FileInputStream("./src\\test\\resources\\prop.properties");
	Properties pro=new Properties();
	pro.load(fis);
	String value=pro.getProperty(val);
	return value;
	}

}
