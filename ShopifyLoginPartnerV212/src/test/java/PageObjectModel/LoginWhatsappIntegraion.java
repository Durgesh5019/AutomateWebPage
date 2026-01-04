package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginWhatsappIntegraion extends PageObjectClass {

	public LoginWhatsappIntegraion(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	
	//Locator
	@FindBy(id="UserId")
	WebElement userName;
	
	@FindBy(id="Password")
	WebElement pass;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginBtn;
	
	
	//Action class
	public void setUserName(String userId) {
		userName.sendKeys(userId);
	}
	public void setpass(String passWords) {
		pass.sendKeys(passWords);
	}
	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	

}
