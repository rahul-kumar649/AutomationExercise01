package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.AccountCreatedPage;
import PageObject.AccountDeletedPage;
import PageObject.AccountInformationPage;
import PageObject.HomePage;
import PageObject.SignUpPage;
import testBase.BaseClass;

public class TC_001 extends BaseClass {

	@Test
	public void verifyFirstTest() {

		logger.info("===== Test Case Started =====");
		try {
			// Home Page
			HomePage hp = new HomePage(driver);
			Assert.assertTrue(hp.verifyAuto(), "Logo not visible on Home Page");
			hp.ClickOnSignUpButton();

			// Sign Up Page
			SignUpPage sp = new SignUpPage(driver);
			Assert.assertTrue(sp.verifyNewSignUp(), "SignUp page not displayed");

			sp.EnterName(p.getProperty("name") + randomeString());
			sp.EnterEmail(p.getProperty("email") + randomeString() + "@gmail.com");
			sp.ClickOnSubmitButton();

			// Account Information Page
			AccountInformationPage acp = new AccountInformationPage(driver);

			acp.ClickOnMaleRadioButton();
			acp.EnterPassword(p.getProperty("password"));
			acp.ClickOnDayDropdown1();
			acp.ClickOnMonthDropdown2();
			acp.ClickOnYearDropdown3();
			acp.ClickOnSignUpCheckBox();
			acp.EnterFirstName(p.getProperty("fname"));
			acp.EnterLastName(p.getProperty("lname"));
			acp.EnterCompanyName(p.getProperty("company"));
			acp.EnterAddress1(p.getProperty("address1"));
			acp.EnterAdresss2(p.getProperty("address2"));
			acp.SelectCountryFromDropdown();
			acp.EnterState(p.getProperty("state"));
			acp.EnterCityname(p.getProperty("city"));
			acp.EnterZipCode(p.getProperty("zip"));
			acp.EnterMobileNumber(p.getProperty("mobile"));
			acp.ClickOnCreateAccountButton();

			AccountCreatedPage acpp = new AccountCreatedPage(driver);
			Boolean Status1 = acpp.VerifyAccountCreatedText();
			Assert.assertTrue(Status1,"Not visible account created");
			acpp.ClickOnContinueButton();
			
			boolean Status2 = hp.VerifyUserNameOnHomePage();
			Assert.assertTrue(Status2,"Username does not displayed");
			hp.ClickOnDeleteAccountButton();

			
			AccountDeletedPage adp = new AccountDeletedPage(driver);
			Assert.assertTrue(adp.VerifyDeleteAccountText(), "Delete Account Text not visible");
			adp.ClickOnContinueButton();

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
