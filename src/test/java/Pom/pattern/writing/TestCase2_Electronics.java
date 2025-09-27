package Pom.pattern.writing;

import org.testng.annotations.Test;

public class TestCase2_Electronics extends BaseClassTest {

	@Test
	public void Electronics() throws Exception {
		TestCase1_login testCase1_login=new TestCase1_login();
		testCase1_login.loginMethod();
		
		Page2_Electronics page2_Electronics=new Page2_Electronics(driver);
		page2_Electronics.Electronics_hover();
		
		Thread.sleep(3000);
		tearDown();
	}
}
