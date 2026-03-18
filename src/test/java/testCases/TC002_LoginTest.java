package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountLoginPage;
import pageObjects.AccountPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(priority =1, groups= {"Sanity", "Master"})
	public void LoginValidation() {
		try {
			logger.info("*** TC002 Login Test Start");
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			AccountLoginPage LP = new AccountLoginPage(driver);
			LP.Email(p.getProperty("email"));
			LP.Password(p.getProperty("pwd"));
			LP.clickLogin();
			
			AccountPage AP= new AccountPage(driver);
			boolean a=AP.isDisplayedAccount();
			Assert.assertTrue(a);
			}
			catch(Exception e) {
				Assert.fail();
			}
			logger.info("*** TC002 Finished");	
	}
}
