package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegisterationTest extends BaseClass {
	


	
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
		
		logger.info("********logger strarting TC001AccountRegisterationTest  ********");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on myAccount link");
		
		hp.clickRegister();
		logger.info("Clicked on Register link");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("Providing customer detail....");
		regpage.setFirstName("john".toUpperCase());
		regpage.setLastName("david".toUpperCase());
		//regpage.setEmail("abcjohuundavif"+"@gmail.com");      // by manualy
		regpage.setEmail(randomString()+ "@gmail.com" );
		regpage.setTelephone(randomNumber());
		
		String password = randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.clickPolicy();
		regpage.clickContinue();
		
		logger.info("Validating expcted massaged.......");
		String Confmsg = regpage.getConfirmationMsg();		
		Assert.assertEquals(Confmsg, "Your Account Has Been Created!");
		
	      } catch (Exception e) {
	            e.printStackTrace();
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	            
	            logger.error("Test failed...");
	    		logger.error("Debug logs...");
	      }
		
	logger.info("********logger finished T C 001AccountRegisterationTest  ********");
	}	
	
}
