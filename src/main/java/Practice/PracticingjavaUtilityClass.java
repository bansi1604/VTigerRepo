package Practice;

import genericUtility.JavaUtility;

public class PracticingjavaUtilityClass {

	public static void main(String[] args) {
		JavaUtility jUtil=new JavaUtility();
		String dateStamp= jUtil.getCalenderDetails("dd-MM-YYYY");
		System.out.println(dateStamp);
		String dateTimeStamp=jUtil.getCalenderDetails("dd-MM-YY hh-mm-ss");
		System.out.println(dateTimeStamp);
		System.out.println(jUtil.generateRandomNumbers(2000));
		
		
	}
	}
