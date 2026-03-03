package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountDeletedPage extends BasePage{

	WebDriverWait wait;
	public AccountDeletedPage(WebDriver driver) {
		super(driver);
		
		wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		
	}
	
	@FindBy(xpath="//b[normalize-space()='Account Deleted!']")
	WebElement lblAccountDeleted;
	
	public boolean VerifyDeleteAccountText() {
		wait.until(ExpectedConditions.visibilityOf(lblAccountDeleted));
		return lblAccountDeleted.isDisplayed();
	}
	
	@FindBy(xpath="//a[normalize-space()='Continue']")
	WebElement btnContinue;
	
	public void ClickOnContinueButton() {
		btnContinue.click();
	}

}
