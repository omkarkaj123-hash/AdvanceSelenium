package TestNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider_Excel {
	@Test(dataProvider = "DataExcel")
	
	public void runexcel(String PhoneName) {
		//System.out.println(PhoneName);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		WebElement search=driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));	
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(search));
		search.sendKeys(PhoneName);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//*[@id="container"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[1]/div[1]
		
		String name = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[1]/div[1]")).getText();
		String price = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[2]/div[1]/div/div[1]")).getText();
		System.out.println(name);
		System.out.println(price);
		
		driver.quit();
		
	}
	
	
	
	@DataProvider
	
	public Object[][] DataExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Dataprovider2.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int count=sh.getLastRowNum();
		Object[][] arr= new Object[count][1];
		for(int i=0;i<count;i++) {
			//if(i>0) {
			arr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();	
			//}
		}
		return arr;
		
		
		
		
		
	}

}






