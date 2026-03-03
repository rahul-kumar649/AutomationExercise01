package PageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;

public class AccountInformationPage extends BasePage {

	WebDriverWait wait;

	public AccountInformationPage(WebDriver driver) {
		super(driver);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "//b[normalize-space()='Enter Account Information']")
	WebElement lblAccountDetais;

	public WebElement VerifyAccountdetailsPage() {
		wait.until(ExpectedConditions.visibilityOf(lblAccountDetais));
		return lblAccountDetais;
	}

	@FindBy(xpath = "//input[@id='id_gender1']")
	WebElement rdoMale;

	public void ClickOnMaleRadioButton() {
		rdoMale.click();
	}

	@FindBy(xpath = "//input[@id='password']")
	WebElement txtPassword;

	public void EnterPassword(String password) {
		txtPassword.sendKeys(password);
	}

	@FindBy(xpath = "//select[@id='days']")
	WebElement drpClick;

	public void ClickOnDayDropdown1() {
		Select select = new Select(drpClick);
		select.selectByIndex(2);
		List<WebElement> option = select.getOptions();
		System.out.println(option.size());

		for (int i = 0; i < option.size(); i++) {
			System.out.println(option.get(i).getText());
		}
	}

	@FindBy(xpath = "//select[@id='months']")
	WebElement drpMonthClick;
	
	public void ClickOnMonthDropdown2() {
		Select select = new Select(drpMonthClick);
		select.selectByIndex(3);
	}
	
	@FindBy(xpath="//select[@id='years']")
	WebElement drpYearClick;
	
	public void ClickOnYearDropdown3() {
	    Select select = new Select(drpYearClick);
	    select.selectByIndex(4);
	}
	
	@FindBy(xpath="//input[@id='newsletter']")
	WebElement chkSignUp;

	public void ClickOnSignUpCheckBox() {
		chkSignUp.click();
	}
	
	@FindBy(xpath="//input[@id='first_name']")
	WebElement txtFirstName;
	
	public void EnterFirstName(String name) {
		txtFirstName.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='last_name']")
	WebElement txtLastName;
	
	public void EnterLastName(String lname) {
		txtLastName.sendKeys(lname);
	}
	
	@FindBy(xpath="//input[@id='company']")
	WebElement txtCompany;
	
	public void EnterCompanyName(String company) {
		txtCompany.sendKeys(company);
	}
	
	@FindBy(xpath="//input[@id='address1']")
	WebElement txtAddress1;
	
	public void EnterAddress1(String address) {
		txtAddress1.sendKeys(address);
	}
	
	@FindBy(xpath="//input[@id='address2']")
	WebElement txtAddress2;
	
	public void EnterAdresss2(String address2) {
		txtAddress2.sendKeys(address2);
	}
	
	@FindBy(xpath="//select[@id='country']")
	WebElement drpCountry;
	
	public void SelectCountryFromDropdown() {
		Select sel = new Select(drpCountry);
		sel.selectByIndex(3);
	}
	
	@FindBy(xpath="//input[@id='state']")
	WebElement txtState;
	
	public void EnterState(String state) {
		txtState.sendKeys(state);
	}
	
	@FindBy(xpath="//input[@id='city']")
	WebElement txtCity;
	
	public void EnterCityname(String city) {
		txtCity.sendKeys(city);
	}
	
	@FindBy(xpath="//input[@id='zipcode']")
	WebElement txtZipCode;
	
	public void EnterZipCode(String zip) {
		txtZipCode.sendKeys(zip);
	}
	
	@FindBy(xpath="//input[@id='mobile_number']")
	WebElement txtMob;
	
	public void EnterMobileNumber(String mobile) {
		txtMob.sendKeys(mobile);
	}
	
	@FindBy(xpath="//button[normalize-space()='Create Account']")
	WebElement btnCreateAccount;
	
	public void ClickOnCreateAccountButton() {
		btnCreateAccount.click();
	}
	
	
	
	
	
}
