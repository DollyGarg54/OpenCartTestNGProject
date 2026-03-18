package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountLoginPage extends BasePage {
	
	public AccountLoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath ="//input[@id='input-email']")
	WebElement Email;
	@FindBy(xpath ="//input[@id='input-password']")
	WebElement Password;
	@FindBy(xpath ="//input[@value='Login']")
	WebElement LoginButton;
	
	public void Email(String email) {
		Email.sendKeys(email);
	}
	public void Password(String password) {
		Password.sendKeys(password);
	}
	public void clickLogin() {
		LoginButton.click();
	}

}
