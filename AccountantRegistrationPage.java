package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountantRegistrationPage extends BasePage{

	public WebDriver driver;
	
	public AccountantRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txtPhone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btnContinue ;
	
	//@FindBy(xpath="//h1[normalixe-space()='Your Account Has Been Created!']")
	@FindBy(xpath="//a[normalize-space()='Continue']")
	WebElement MsgConfirmation;
	
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
		}
	
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);
		}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
		}
	
	
	public void setTelphone(String tel) {
		txtPhone.sendKeys(tel);
		}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
		}
	
	public void setConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);
		}
	
	public void clickPolicy() {
		chkdPolicy.click();
		}
	
	public void clickContinue() {
		btnContinue.click();
		}
	
	public void clickMsgConfirmation() {
		MsgConfirmation.click();
		}
}
