package testCases;
import org.testng.Assert;

import org.testng.annotations.Test;

import pageObjects.AccountRegistration;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	

	@Test
	public void verifyAccountRegistration() {
		
		logger.info("******************************Statrting TC001 AccountRegistration Test******************************");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link");

		hp.clickregisterink();
		logger.info("Clicked on Registration Link");
		AccountRegistration register = new AccountRegistration(driver);
		logger.info("**User Information**");
		register.enterFirstName(randomString().toUpperCase());
		logger.info("Entered First Name");
		
		register.enterLastName(randomString().toUpperCase());
		logger.info("Entered Second Name");
		
		register.enterEmail(randomString() + "@gmail.com");
		logger.info("Entered Email Address");

		register.enterTelephone(randomNumbers());
		logger.info("Entered Telephone number");
		
		String pass = randomAlphaNumeric();
		
		register.enterPassword(pass);
		logger.info("Entered Password");
		
		register.enterConfirmPassword(pass);
		logger.info("Entered Confirm Password");

		register.acceptPrivacyPolicy();
		logger.info("Clicked Privacy Policy");
		
		register.clickContinue();
		logger.info("Clicked on Continue Button");

		logger.info("Validating Expected Message");
		String confirmMessage = register.getSuccessMessage();
		Assert.assertEquals(confirmMessage, "Your Account Has Been Created!");
		
	}
	catch(Exception e){
	//logger.error("Test Failed");
	//logger.debug("Bebug Logs...");
	  logger.error("Test Failed due to exception: " + e.getMessage(), e);  // logs full stacktrace
	    Assert.fail("Test Failed due to exception: " + e.getMessage());      // pass failure reason
	}

	logger.info("******************************Statrting TC001 AccountRegistration Test******************************");
	}

}
