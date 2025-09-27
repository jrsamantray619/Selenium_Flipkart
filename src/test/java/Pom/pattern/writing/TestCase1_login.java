package Pom.pattern.writing;

import org.testng.annotations.Test;

public class TestCase1_login extends BaseClassTest {

	@Test
	public void loginMethod() throws Exception {
		setUp();
		Page1_login page1_login=new Page1_login(driver);
		page1_login.login_hover();
		page1_login.click_Sign_Up();
		page1_login.loginCredentials("589515632235431");
		page1_login.validateErrorMessage();
	}
	
}
