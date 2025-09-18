package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestN {
	
	@Test(priority = 1)
	
	public void create() {
	Reporter.log("create", true);
	}

	@Test(priority = 2)
	public void update()
	{
		Reporter.log("update",true);
	}
	
	@Test(priority = 3)
	public void delete()
	{
		Reporter.log("delete",true);
	}
}
