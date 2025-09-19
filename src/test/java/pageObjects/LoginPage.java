package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//input[@id='input-email']")
	WebElement loginEmailID;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement loginPassword;
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginButton;
	
	public void enterEmailId(String email) {
		loginEmailID.sendKeys(email);
	}
	public void enterPassword(String password) {
		loginPassword.sendKeys(password);
	}
	public void clickLogin() {
		loginButton.click();
	}
	
}
