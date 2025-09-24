package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement usernameTextField;
	
	@FindBy(xpath="//input[@type='password']")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement loginButton;
	
	//Initialization of WebElement
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//public getter
	public WebElement getUsernameTextField()
	{
		return usernameTextField;
	}
	public WebElement getPasswordTextField()
	{
		return passwordTextField;
	}
	public WebElement getloginButton()
	{
		return loginButton;
	}
	
	//Utilization of WenElement
	/**
	 * This is a business library /user defined method to perform login operation to webapplication
	 * @param UN
	 * @param PWD
	 */
	public void loginToApplication(String UN,String PWD)
	{
		getUsernameTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getloginButton().click();
	}
}
