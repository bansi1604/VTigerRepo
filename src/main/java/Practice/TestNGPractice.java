package Practice;

import org.testng.annotations.Test;

public class TestNGPractice
{
	@Test(priority = 2)
	public void createUser()
	{
		System.out.println("User Created");
	}
	
	@Test(priority = 1,dependsOnMethods = {"deleteUser"})
	
	public void modifyUser()
	{
		System.out.println("User modified");
	}
	@Test(priority = 3,invocationCount = 2)
	public void deleteUser()
	
	{
		System.out.println("User Deleted");
	}
	
}
