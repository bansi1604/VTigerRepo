package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass
{
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public WebDriver driver;
	public static WebDriver sDriver;         //used only for listeners
	
	@BeforeSuite
	public void dbConnection()
	{
		System.out.println("DB connection created");
	}
	@BeforeClass
	public void launchBrowser(@Optional("chrome") String BROWSER)throws IOException
	{
		if(BROWSER.equals("chrome"))
			driver=new ChromeDriver();
		else if(BROWSER.equals("edge"))
			driver=new ChromeDriver();
		else if(BROWSER.equals("firefox"))
			driver=new ChromeDriver();
		else
			driver=new ChromeDriver();
			
		sDriver=driver;            //initializing the static driver
		
		
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 20);
		String URL=pUtil.getDataFromPropertiesFile("url");
		sUtil.getApplication(driver, URL);
		System.out.println("Browser launched Successfuly");
	}
	@BeforeMethod(alwaysRun = true)
	public void loginOperation()throws IOException
	{
		LoginPage lop=new LoginPage(driver);
		String UN=pUtil.getDataFromPropertiesFile("username");
		String PWD=pUtil.getDataFromPropertiesFile("password");
		lop.loginToApplication(UN,PWD);
		System.out.println("Login done successfuly");
	}
	
	@AfterMethod
	public void logoutOperation()
	{
		HomePage hp=new HomePage(driver);
		hp.signOutOperation(driver);
		System.out.println("Logout done successfuly");
	}
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
		System.out.println("Browser closed successfuly");
	}
	@AfterSuite
	public void closeDBConnection()
	{
		System.out.println("DB connection closed");
	}
}

