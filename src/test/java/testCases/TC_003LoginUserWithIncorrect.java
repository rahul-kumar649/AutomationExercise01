package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.SignUpPage;
import testBase.BaseClass;

public class TC_003LoginUserWithIncorrect extends BaseClass{

	
	@Test
	public void VerifyCredentials() {
		HomePage hm = new HomePage(driver);
		hm.verifyAuto();
		Assert.assertTrue(hm.verifyAuto(),"Home Page not displayed");
		hm.ClickOnSignUpButton();
		
		SignUpPage sp = new SignUpPage(driver);
		sp.VerifyLoginPage();
		sp.EnterEmailAddress(p.getProperty("name")+randomeString()+ "@gmail.com");
		sp.EnterPassword(p.getProperty("password"));
		sp.ClickOnLoginButton();
		String conMsg = sp.GetErrorMessage();
		Assert.assertEquals(conMsg, "Error not displayed");
		
	}
}
