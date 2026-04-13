package TestClasses;


import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Utilities.ListenerImplementation;


import PageClasses.LoginPage;
import Utilities.BaseClass;

@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass {
	
	
	@Test(priority=0,retryAnalyzer=Utilities.RetryAnalyzer.class)
	
	public static void executeLogintest()
	{
		
		
		addExplicitWait(LoginPage.getUserName());
		driver.findElement(LoginPage.getUserName()).sendKeys("Admin");
		
		addExplicitWait(LoginPage.getContinueButton());
		driver.findElement(LoginPage.getContinueButton()).click();
		
		addExplicitWait(LoginPage.getPassword());
		driver.findElement(LoginPage.getPassword()).sendKeys("Admin123");
		
		addExplicitWait(LoginPage.getSubmitButton());
		driver.findElement(LoginPage.getSubmitButton()).click();
		
		
		addImplicitWait();
		System.out.println(getTitle());
		
		
		
		
		
		
	}
	
	
	
	

}
