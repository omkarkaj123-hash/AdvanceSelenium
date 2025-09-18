package POM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class PomCall {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		FileInputStream fis= new FileInputStream("./src\\test\\resources\\prop.properties");

		Properties prop = new Properties();	
		prop.load(fis);
		
		String URL=prop.getProperty("url").toString();
		String Username=prop.getProperty("username").toString();
		String password=prop.getProperty("pass").toString();
		
		
		System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\omkar\\\\Dropbox\\\\My PC (LAPTOP-MSP029LP)\\\\Downloads\\\\edgedriver_win64 (5)\\\\msedgedriver.exe");
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		System.out.println(URL);
		driver.get(URL);
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(Username);
		lp.getPass().sendKeys(password);
		lp.getLogin().click();
		Thread.sleep(5000);
		
		
		
	}

}
