package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test
	public void verify_login() {
		try {
			logger.info("**********Statrting TC002 LoginPage Test**********");

			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLoginink();

			LoginPage lp = new LoginPage(driver);
			lp.enterEmailId(prop.getProperty("email"));
			lp.enterPassword(prop.getProperty("password"));
			lp.clickLogin();

			MyAccountPage mcp = new MyAccountPage(driver);
			boolean targetPage = mcp.isMyAccountPageExists();
			// Assert.assertEquals(targetPage, true,"Login Failed");
			Assert.assertTrue(targetPage);
		} catch (Exception e) {
			Assert.fail();
		}
		logger.info("********** Finished Login Page**********");

	}
}
