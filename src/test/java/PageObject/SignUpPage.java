package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;

public class SignUpPage extends BasePage{

	public WebDriverWait wait;
	
	public SignUpPage(WebDriver driver) {
		super(driver);
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	@FindBy(xpath="//h2[normalize-space()='New User Signup!']")
	WebElement lblNewSignUp;
	
	public boolean verifyNewSignUp() {
	    wait.until(ExpectedConditions.visibilityOf(lblNewSignUp));
	    return lblNewSignUp.isDisplayed();
	}
	
	@FindBy(xpath="//input[@placeholder='Name']")
	WebElement txtname;
	
	public void EnterName(String name) {
		txtname.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@data-qa='signup-email']")
	WebElement txtEmail;
	
	public void EnterEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	@FindBy(xpath="//button[normalize-space()='Signup']")
	WebElement btnSubmit;
	
	public void ClickOnSubmitButton() {
		btnSubmit.click();
	}
	
	@FindBy(xpath="//h2[normalize-space()='Login to your account']")
	WebElement lblLogin;
	
	public boolean VerifyLoginPage() {
		wait.until(ExpectedConditions.visibilityOf(lblLogin));
		return lblLogin.isDisplayed();
	}
	
	@FindBy(xpath="//input[@data-qa='login-email']")
	WebElement txtEmaill;
	
	public void EnterEmailAddress(String emaill) {
		txtEmaill.clear();
        txtEmaill.sendKeys(emaill);
	}
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txtPassword;
	
	public void EnterPassword(String password) {
		txtPassword.clear();
        txtPassword.sendKeys(password);
	}
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btnLogin;
	
	public void ClickOnLoginButton() {
		btnLogin.click();
	}
	
	@FindBy(xpath="//p[normalize-space()='Your email or password is incorrect!']")
	WebElement lblError;
	
	public String GetErrorMessage() {
		return lblError.getText();
	}


		
	}
	
	


