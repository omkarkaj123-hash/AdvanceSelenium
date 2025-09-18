package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {
	
	@Test
	
	public void create() {
		Reporter.log("Create Executed",true);
	}
	
	@Test
	public void update()
	{
		Reporter.log("Updated Executed",true);
	}
	
	@Test(dependsOnMethods = {"update","create"})
	public void Delete()
	{
		Reporter.log("Delete Executed",true);
	}
	
}
