package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountCreatedPage extends BasePage {
	
	WebDriverWait wait;

	public AccountCreatedPage(WebDriver driver) {
		super(driver);
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
	}
	
	@FindBy(xpath="//b[normalize-space()='Account Created!']")
	WebElement lblAccountCreated;
	
	public Boolean  VerifyAccountCreatedText() {
		wait.until(ExpectedConditions.visibilityOf(lblAccountCreated));
		return lblAccountCreated.isDisplayed();
	}
	
	@FindBy(xpath="//a[normalize-space()='Continue']")
	WebElement btnContinue;
	
	public void ClickOnContinueButton() {
		btnContinue.click();
	}
	
	

}
