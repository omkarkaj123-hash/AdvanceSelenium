package GenericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Getdate {

	public String currentdate()
	{
		Date currntdate= new Date();
		SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = sim.format(currntdate);
		return currentdate;
		
	}
	
	public String nextdate(int day) {
		Date dt=new Date();
		SimpleDateFormat simp=new SimpleDateFormat("dd-MM-yyyy");
		simp.format(dt);
		
		Calendar cal= simp.getCalendar();
		cal.add(cal.DAY_OF_MONTH,day);
		String reqdate = simp.format(cal.getTime());	
		return reqdate;
		
	}
	
}
