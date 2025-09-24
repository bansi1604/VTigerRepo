package Practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softAssertion
{
	@Test
	public void softAssertionPractice()
	{
		String expectedValue="Selenium";
		String actualValue="Selenium";
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualValue, expectedValue);
		s.assertFalse(actualValue.equals(expectedValue));
		System.out.println("Soft assertion strict level validation successful");
		s.assertAll();
	}
	@Test
	public void containsLevelComparisionSoftAssertion()
	{
		String expectedValue="ava";
		String actualValue="Java";
		SoftAssert s=new SoftAssert();
		s.assertTrue(actualValue.contains(expectedValue));
		System.out.println("Soft assertion contains level validation successful");
		s.assertAll();
		
	}
	
}
