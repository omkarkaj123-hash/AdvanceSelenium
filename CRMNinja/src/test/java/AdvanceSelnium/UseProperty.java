package AdvanceSelnium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class UseProperty {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
	System.setProperty("webdriver.edge.driver", "C:\\\\Users\\\\omkar\\\\Dropbox\\\\My PC (LAPTOP-MSP029LP)\\\\Downloads\\\\edgedriver_win64 (5)\\\\msedgedriver.exe");	
		
	FileInputStream file= new FileInputStream("C:\\Users\\omkar\\OneDrive\\Desktop\\SeleniumQ\\CRMNinja\\src\\test\\resources\\prop.properties");
	Properties prop=new Properties();
	prop.load(file);
	String browser=prop.getProperty("browser");
	String URL=prop.getProperty("url");
	//System.out.println(URL);
	
	WebDriver driver=null;
	
	if(browser.contains("edge"))
	{
		driver=new EdgeDriver();
        
	}
	else if(browser.contains("chrome"))
	{
		driver=new ChromeDriver();
		
	}
	else if (browser.contains("firefox"))
	{
		driver=new FirefoxDriver();
		
	}
	driver.get(URL);
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	driver.manage().window().maximize();
	
	
	
	

	}

}
