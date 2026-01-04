package PageObjectModel;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.ui.ExpectedConditions;


public class PageObjectClass extends ParentClass {

	
	//Constructor
	public PageObjectClass(WebDriver driver) {
		super(driver);
		
	}
	//Locator
	
	
	@FindBy(xpath="//ul[@class='lg:flex hidden items-center']//a[@aria-label='External source: Log in'][normalize-space()='Log in']")
	WebElement LoginBTN;
	@FindBy(xpath="//input[@id='account_email']")
	WebElement emailInputField;
	

	
	@FindBy(xpath = "//button[.//span[@class='ui-button__text']]")
	WebElement continueBtn;

	@FindBy(xpath="//input[@id='account_password']")
	WebElement Password;
	
	@FindBy(xpath="//button[@name='commit']")
	WebElement loginbtn;
	
	@FindBy(xpath="//span[@class='Polaris-Text--root Polaris-Text--bodyMd']")
	WebElement clickOnshop;
	
	//App distribution
	@FindBy(xpath="//span[normalize-space()='App distribution']")
	WebElement appdistribution;
	
	//Click on whatsapp app
	@FindBy(xpath="//tbody/tr[1]/td[5]/a[1]/span[1]/span[1]")
	WebElement WhatsappApp;
	
	
	@FindBy(xpath="//a[contains(@class,'choose-account-card')]")
	WebElement accountCard;
	
	
	//Install app
	@FindBy(xpath="//a[normalize-space()='Install app']")
	WebElement InstallApp;
	
//	//scroll page
//	@FindBy(xpath="//h6[normalize-space()='VFDemo5Dec']")
//	By shopName;
//	
	

			
	
	
	
	//Action method
	public void ClickSignUpBTN() {
		wait.until(ExpectedConditions.elementToBeClickable(LoginBTN)).click();

		
	}
	public void setEmail(String email) {
		emailInputField.sendKeys(email);
		
	}

	public void ClickContinueBTN() {
	    wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
	    continueBtn.click();
	}
	public void setPass(String pass) {
		Password.sendKeys(pass);
		
		
	}
	public void clickLoginBTN() {
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
		loginbtn.click();
	}
	public void setClickshop() {
		clickOnshop.click();
	}
	
	public void clickAppdistribution() {
		appdistribution.click();
		
	}
	public void clickWhatsapplink() {
		 WhatsappApp.click();
	}
	
	public void clickVisibleAccount() {

	    // switch to new tab
	    String parent = driver.getWindowHandle();
	    wait.until(d -> d.getWindowHandles().size() > 1);    //Use Lambda function

	    for (String win : driver.getWindowHandles()) {
	        if (!win.equals(parent)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }
	    wait.until(ExpectedConditions.elementToBeClickable(accountCard));

	    accountCard.click();
	}
	
	public void ClickOnInstallApp() {
		InstallApp.click();;
	}
	
	
		
		
		
	public void clickShopName() {

	    String parent = driver.getWindowHandle();

	    // Wait until new window appears
	    wait.until(d -> d.getWindowHandles().size() > 1);

	    // Switch to latest window
	    for (String win : driver.getWindowHandles()) {
	        if (!win.equals(parent)) {
	            driver.switchTo().window(win);
	        }
	    }

	    // 🔑 VERY IMPORTANT: Wait for URL or element unique to child page
	    wait.until(ExpectedConditions.urlContains("shopify.com"));

	    By shopName = By.xpath("//h6[contains(text(),'VFDemo')]");

	    WebElement shop = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(shopName)
	    );

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView(true);", shop);

	    shop.click();

	    // 🔥 AGAIN wait for navigation to complete
	    wait.until(ExpectedConditions.not(
	        ExpectedConditions.urlToBe(parent)
	    ));
	}

	
	
	

}


 