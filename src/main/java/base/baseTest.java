package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;
import util.ConfigReader;

public class baseTest {

	@BeforeMethod
	public void setUp() {
		DriverFactory.initDriver();
		DriverFactory.getDriver().get(ConfigReader.getValue("url"));
	}
	
	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
