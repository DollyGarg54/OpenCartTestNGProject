package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(priority=1, groups={"Regression", "Master"})
	public void verify_account_registration() {
		try {
		logger.info("*** Starting TC001_AccountRegistrationTest ***");
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link.. ");
		hp.clickRegister();
		logger.info("Clicked on Register Link.. ");
		AccountRegistrationPage RP = new AccountRegistrationPage(driver);
		logger.info("Providing customer details... ");
		RP.setFirstName(randomString().toUpperCase());
		RP.setLastname(randomString().toUpperCase());
		RP.setEmail(randomString()+"@gmail.com");// randomly generate the email
		RP.setTelephone(randomNumber());
		String password = randomAlphaNumeric();
		RP.setPassword(password);
		RP.setConfirmPassword(password);
		RP.setPrivacyPolicy();
		RP.clickContinue();
		logger.info("Validating expected message..");
		String confmg = RP.getConfirmationMsg();
		if(confmg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Failed..");
			logger.debug("Debug logs..");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("*** Finished TC001_AccountRegistrationTest ***");
		}

}
