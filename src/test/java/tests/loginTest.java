package tests;

import org.testng.annotations.Test;

import base.baseTest;
import pages.LoginPage;

public class loginTest extends baseTest{
	
	@Test
	public void testlogin() {
		LoginPage lp = new LoginPage();
		lp.login("Admin", "admin123");
	}

}
