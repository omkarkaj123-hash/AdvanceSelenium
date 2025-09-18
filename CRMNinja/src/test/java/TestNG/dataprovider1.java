package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider1 {

	@Test(dataProvider = "meth")
	public void run(String Name, String Job) {
		System.out.println(Name+"=="+Job);
	}
	
	
	@DataProvider
	public Object[][] meth(){
		Object[][] arr=new Object[3][2];
		
		arr[0][0]="Omkar";
		arr[0][1]="Sr Eng";
		
		arr[1][0]="Dedya";
		arr[1][1]="Lead";
		
		arr[2][0]="Vai";
		arr[2][1]="Manager";
		
		return arr;
	}
	
	
}
