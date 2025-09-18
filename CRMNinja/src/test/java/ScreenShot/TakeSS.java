package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class TakeSS {
	
	@Test
	
	
	public void run() throws IOException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Date dt=new Date();
		String newDate = dt.toString().replace(" ","").replace(":","_");
		System.out.println(newDate);
		//TakesScreenshot ss=(TakesScreenshot) driver;
		//File src = ss.getScreenshotAs(OutputType.FILE);
		//File fos=new File("./abc.png");
		//FileHandler.copy(src, fos);
		driver.quit();
	}

}
