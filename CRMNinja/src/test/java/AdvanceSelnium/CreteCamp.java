package AdvanceSelnium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreteCamp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.edge.driver", "C:\\Users\\omkar\\Dropbox\\My PC (LAPTOP-MSP029LP)\\Downloads\\edgedriver_win64 (5)\\msedgedriver.exe");
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		//driver.findElement(By.xpath(""))
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("rmgyantra");
		driver.findElement(By.xpath("//*[@id='inputPassword']")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.xpath("//*[@name='campaignName']")).sendKeys("OmkarK");
		driver.findElement(By.xpath("//*[@name='targetSize']")).sendKeys("19");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement msg = driver.findElement(By.xpath("//div[@role='alert']"));
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(msg));
		
		String toastmsg= msg.getText();
		if(toastmsg.contains("OmkarK"))
		{
			System.out.println("Created");
		}else {
			System.out.println("NOt Created");
		}
		Thread.sleep(5000);
		WebElement USerIcon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		wait.until(ExpectedConditions.visibilityOf(USerIcon));
		act.moveToElement(USerIcon).click();
		USerIcon.click();
		driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		
	
	}

}
