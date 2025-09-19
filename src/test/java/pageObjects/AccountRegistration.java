package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistration extends BasePage {

	public AccountRegistration(WebDriver driver){
		super(driver);

		
	}
	
	   // Registration form fields
    @FindBy(id = "input-firstname")
    WebElement firstName;

    @FindBy(id = "input-lastname")
    WebElement lastName;

    @FindBy(id = "input-email")
    WebElement email;

    @FindBy(id = "input-telephone")
    WebElement telephone;

    @FindBy(id = "input-password")
    WebElement password;

    @FindBy(id = "input-confirm")
    WebElement confirmPassword;

    // Newsletter radio buttons
    @FindBy(xpath = "//input[@name='newsletter' and @value='1']")
    WebElement subscribeYes;

    @FindBy(xpath = "//input[@name='newsletter' and @value='0']")
    WebElement subscribeNo;

    // Privacy Policy checkbox
    @FindBy(name = "agree")
    WebElement privacyPolicyCheckbox;

    // Continue button
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueBtn;

    // Success message (after registration)
    @FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
    WebElement successMsg;
	
//    public void enterFirstName(String fname) {
//        firstName.sendKeys(fname);
//    }
    public void enterFirstName(String fname) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(firstName));
        firstName.sendKeys(fname);
    }

    public void enterLastName(String lname) {
        lastName.sendKeys(lname);
    }

    public void enterEmail(String mail) {
        email.sendKeys(mail);
    }

    public void enterTelephone(String phone) {
        telephone.sendKeys(phone);
    }

    public void enterPassword(String pass) {
        password.sendKeys(pass);
    }

    public void enterConfirmPassword(String pass) {
        confirmPassword.sendKeys(pass);
    }
    public void acceptPrivacyPolicy() {
        privacyPolicyCheckbox.click();
    }

    public void clickContinue() {
        continueBtn.click();
    }
    
    public String getSuccessMessage() {
       try {
    	   return successMsg.getText();
       }
       catch(Exception e){
    	   return e.getMessage();
    	   
       }
    }

}
