package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import factory.DriverFactory;

public class basePage {

	private WebDriver driver;
	
	public basePage() {
		this.driver = DriverFactory.getDriver();
		PageFactory.initElements(driver, this);
	}
}
