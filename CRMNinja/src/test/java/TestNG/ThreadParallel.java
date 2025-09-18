package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadParallel {	
	@Test(invocationCount =5,threadPoolSize =5)	
	public void parallel()
	{
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.google.com/");
		//driver.get("https://www.google.com/");
		Reporter.log("Login Success",true);
		driver.quit();
	}
}
