package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.basePage;
import factory.DriverFactory;

public class LoginPage extends basePage{
	
	public LoginPage() {
		super();
	}
	
	@FindBy(name= "username")
	private WebElement username;

	@FindBy(name= "password")
	private WebElement password;
	
	@FindBy(xpath= "button[type='submit']")
	private WebElement loginbtn;
	
	public void login(String user, String pass) {
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbtn.click();
	}
	
	public String getDashboardPageTitle() {
		return DriverFactory.getDriver().getTitle();
	}
}
