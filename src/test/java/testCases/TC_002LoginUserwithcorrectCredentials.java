package testCases;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.AccountDeletedPage;
import PageObject.HomePage;
import PageObject.SignUpPage;
import testBase.BaseClass;

public class TC_002LoginUserwithcorrectCredentials extends BaseClass {
	
	@Test
	public void LoginWithValidCred() {
		HomePage hp = new HomePage(driver);
		hp.verifyAuto();
		Assert.assertTrue(hp.verifyAuto(),"Home page logo not visible");
		hp.ClickOnSignUpButton();
        
		SignUpPage sp = new SignUpPage(driver);
		sp.VerifyLoginPage();
		Assert.assertTrue(sp.VerifyLoginPage(),"Login details not displayed");
		sp.EnterEmailAddress(p.getProperty("emaill"));
		sp.EnterPassword(p.getProperty("pass"));
		sp.ClickOnLoginButton();
        hp.VerifyUserNameOnHomePage();
        Assert.assertTrue(hp.VerifyUserNameOnHomePage(),"Username not displayed");
        hp.ClickOnDeleteAccountButton();

        AccountDeletedPage adp = new AccountDeletedPage(driver);
        adp.VerifyDeleteAccountText();
        Assert.assertTrue(adp.VerifyDeleteAccountText(),"Account not deleted successfuly");
        
	}

}
