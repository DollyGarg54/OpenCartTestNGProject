package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountLoginPage;
import pageObjects.AccountPage;
import pageObjects.HomePage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginTest_DDT extends BaseClass{
	
	@Test(dataProvider="LoginData", dataProviderClass = DataProviders.class, groups= {"Master"})
	public void verify_LoginDDT(String username, String password, String exp) {
		logger.info("*** TC003 Login Test BDD Start");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		AccountLoginPage LP = new AccountLoginPage(driver);
		LP.Email(username);
		LP.Password(password);
		LP.clickLogin();
		
		AccountPage AP= new AccountPage(driver);
		boolean TargetPage=AP.isDisplayedAccount();
		
		if(exp.equalsIgnoreCase("Valid")) {
			if(TargetPage==true) {
				AP.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid")) {
			if(TargetPage==true) {
				AP.clickLogout();
				Assert.fail();
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("*** TC003 Finished");	
}

}
