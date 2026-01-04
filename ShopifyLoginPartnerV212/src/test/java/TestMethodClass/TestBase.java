package TestMethodClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class TestBase {
public WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shopify.com/in/partners");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	

//	@AfterClass
//	public void closeBrowser() {
//		driver.close();
//		
//	}

}
