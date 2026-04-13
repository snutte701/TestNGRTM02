package PageClasses;

import org.openqa.selenium.By;

public class LoginPage {
	
	
	public static By getUserName()
	{
		return By.xpath("//input[@id='username']");
	}
	
	public static By getContinueButton()
	{
		return By.xpath("//button[@type='button']");
	}
	
	public static By getPassword()
	{
		return By.xpath("//input[@id='password']");
	}
	
	
	public static By getSubmitButton()
	{
		return By.xpath("//button[@type='submit']");
	}
	

}
