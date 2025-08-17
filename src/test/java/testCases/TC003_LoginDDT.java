package testCases;
/*
 data is valid -- login success - test pass - login
 data is valid -- login failed - test fail
 
 data is invalid -- login success - test fail - logout 
 data is invalid 0-- login failed - test pass 
 * */

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="Datadriven")
	public void verify_login(String email,String pwd, String exp) {
		
		logger.info("********Stating TC_003_LoginDDT*********");
		
		//home page
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//login
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
		//myaccount page
		MyAccountPage macc = new MyAccountPage(driver);
		Boolean targetPage = macc.isMyAccountPageExists();
	
		if(exp.equalsIgnoreCase("valid")) {
			if(targetPage==true) {
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("invalid")) {
			if(targetPage==true) {
				macc.clickLogout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		
		logger.info("********Finished TC_003_LoginDDT*********");
	}
}
