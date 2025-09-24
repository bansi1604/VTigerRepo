package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class hardAssertion 
{
	@Test
	public void strictLevelComparisionAssertion()
	{
		String expectedValue="Raju";
		String actualValue="Raj";
		//Assert.assertEquals(actualValue,expectedValue);
		Assert.assertTrue(actualValue.equals(expectedValue));
		System.out.println("Hard Assertion strict Level validation Executed");
	}
	
}
