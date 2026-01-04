package PageObjectModel;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.WebDriverWait;

public class ParentClass {
	WebDriverWait wait;
	WebDriver driver;
	public ParentClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	
	


	
	

}
