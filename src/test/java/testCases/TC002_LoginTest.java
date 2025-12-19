package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
		@Test (groups= {"Sanity","Master"})
		public void verify_login() {
		logger.info("******Starting TC2_loginTest**********");
		
		try{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("**clicked on My Account Link***");
		
		hp.clicklogin();
		logger.info("**clicked on login Link***");
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setpassword(p.getProperty("password"));
		lp.clickLogin();
		
		MyAccountPage mp=new MyAccountPage(driver);
		boolean targetPage=mp.ismyaccountPageExist();
		Assert.assertTrue(targetPage);
		
		}catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("***Finished TC002***");
}
}
