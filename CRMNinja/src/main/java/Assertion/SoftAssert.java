package Assertion;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;





public class SoftAssert {
@Test

public void run() {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://google.com");
		String Exp="google";
		
		String Title = driver.getTitle();
	org.testng.asserts.SoftAssert sf=new org.testng.asserts.SoftAssert();
	sf.assertEquals(Exp, Title);
	sf.assertAll();
	
	
}

}
