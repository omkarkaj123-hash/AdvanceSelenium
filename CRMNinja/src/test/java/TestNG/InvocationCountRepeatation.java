package TestNG;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCountRepeatation {
	
	
	@Test(invocationCount = 1)
	
	public void Repeatation()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Reporter.log("Login Success");
		//driver.quit();
	}

}
