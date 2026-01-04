package TestMethodClass;




import org.testng.annotations.*;

import PageObjectModel.LoginWhatsappIntegraion;
import PageObjectModel.PageObjectClass;

public class TestClass extends TestBase {
	
	
	
	@Test(priority=1)
	public void TestCase() {
		PageObjectClass db=new PageObjectClass(driver);
		db.ClickSignUpBTN();
		db.setEmail("drai05019@gmail.com");
		db.ClickContinueBTN();
		db.setPass("kmclu@1234");
		db.clickLoginBTN();
		db.setClickshop() ;
		db. clickAppdistribution();
		db.clickWhatsapplink();
		db. clickVisibleAccount();
		db.ClickOnInstallApp();
		db.clickShopName();
		
	}
	@Test(priority=2)
	public void WhatsappLoginPage() {
		LoginWhatsappIntegraion WP=new LoginWhatsappIntegraion(driver);
		WP.setUserName("Demoanandtrainf44b5r1myb");
		WP.setpass("sa09ocg60433qk70bmpawhyv3h02gmzq");
		WP.clickLoginBtn();
	}
	
	
	
	
	
	
	

}
