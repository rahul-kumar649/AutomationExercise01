package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

	public WebDriverWait wait;

	public HomePage(WebDriver driver) {
		super(driver);

		 wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@FindBy(xpath = "//img[@alt='Website for automation practice']")
	WebElement Verifyimg;

	public boolean verifyAuto() {
		return Verifyimg.isDisplayed();
	}

	@FindBy(xpath = "//a[normalize-space()='Signup / Login']")
	WebElement BtnSignUp;

	public void ClickOnSignUpButton() {
		wait.until(ExpectedConditions.elementToBeClickable(BtnSignUp));
		BtnSignUp.click();
	}
	
	@FindBy(xpath="//*[contains(text(),' Logged in as ')]")
	WebElement lblUserName;
	
	public boolean VerifyUserNameOnHomePage() {
		wait.until(ExpectedConditions.visibilityOf(lblUserName));
		return lblUserName.isDisplayed();
	}
	
	@FindBy(xpath="//a[normalize-space()='Delete Account']")
	WebElement btnDeleteAccount;
	
	public void ClickOnDeleteAccountButton() {
		btnDeleteAccount.click();
	}
	
	
	


}
