package AdvanceSelnium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//Set Edge System Property		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\omkar\\Dropbox\\My PC (LAPTOP-MSP029LP)\\Downloads\\edgedriver_win64 (5)/msedgedriver.exe");
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//Open Browser
		driver.get("http://49.249.28.218:8098/");

//Login Page
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("rmgyantra");
		driver.findElement(By.xpath("//*[@id='inputPassword']")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(5000);
		
		
		driver.findElement(By.xpath("//a[text()='Products']")).click();  // Click on Product
		driver.findElement(By.xpath("//*[@class='btn btn-info']")).click();
		
		driver.findElement(By.xpath("//*[@name='productName']")).sendKeys("IphoneFold1");
		WebElement DD = driver.findElement(By.xpath("//*[@name='productCategory']"));
		Select st= new Select(DD);
		st.selectByValue("Furniture");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@name='quantity']")).clear();
		driver.findElement(By.xpath("//*[@name='quantity']")).sendKeys("19");
		driver.findElement(By.xpath("//*[@name='price']")).clear();
		driver.findElement(By.xpath("//*[@name='price']")).sendKeys("20");
		
		
//DropDown Selection Code
		
		WebElement DD1 = driver.findElement(By.xpath("//select[@name='vendorId']"));
		Select st1= new Select(DD1);
		st1.selectByIndex(1);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
//Check ALert
		
		WebElement msg = driver.findElement(By.xpath("//div[@role='alert']"));

		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(msg));
		
		String toastmsg= msg.getText();
		if(toastmsg.contains("IphoneFold1"))
		{
			System.out.println("Created");
		}else {
			System.out.println("NOt Created");
		}
		
		
//LogOut Code
		
		Thread.sleep(5000);
		WebElement USerIcon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		wait.until(ExpectedConditions.visibilityOf(USerIcon));
		act.moveToElement(USerIcon).click().perform();
		//USerIcon.click();
		driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		
//Close Browser
		driver.quit();
		
	}

}
