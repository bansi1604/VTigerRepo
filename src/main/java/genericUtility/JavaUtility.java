package genericUtility;


import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility
{
	/**
	 * This is a generic method to generate random number for the given bound
	 * @param pattern
	 * @return
	 */
	public String getCalenderDetails(String pattern)
	{
		Calendar cal= Calendar.getInstance();
		Date d= (Date) cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat(pattern);
		String value=sdf.format(d);
		return value;
		
	}
	/*
	 * This is a generic method to generate random number for the given bound
	 */
	public int generateRandomNumbers(int bound)
	{
		Random r=new Random();
		int number=r.nextInt(bound);
		return number;
	}
}
