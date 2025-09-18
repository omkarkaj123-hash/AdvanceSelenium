package BaseConf;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Base {

WebDriver driver;
public static  WebDriver sd=null;
	
@BeforeSuite
public void beforesuit() {
	
	System.out.println("Print Before Suit DB COnnection");
}	
@Parameters("BROWSER")

@BeforeClass
public void beforclass(String Browser) {
	String BROWSER=Browser;
	if(BROWSER.contains("Edge"))
	{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\omkar\\Dropbox\\My PC (LAPTOP-MSP029LP)\\Downloads\\edgedriver_win64 (5)\\msedgedriver.exe");
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
	}
	else if(BROWSER.contains("Chrome"))
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
	}
	sd= new ChromeDriver();
	System.out.println("Print beforclass Browser launch");
}

@BeforeMethod
public void beformethod() {
	
	System.out.println("Print beformethod login Application");
}


@AfterMethod
public void aftermethod() {
	
	System.out.println("Print aftermethod logout Application");
}
@AfterClass
public void afterclass() {
	
	System.out.println("Print afterclass Browser closed");
}

@AfterSuite
public void afteresuit() {
	
	System.out.println("Print after Suit DB COnnection closed");
}	


}
