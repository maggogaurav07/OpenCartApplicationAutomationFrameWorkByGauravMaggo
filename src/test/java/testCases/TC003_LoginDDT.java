package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups= {"DataDriven"})
	public void verify_loginDDT(String email, String pwd, String exp) {
		logger.info("*****Startiung TC003_LogonDDT**");
		
		try{
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			logger.info("**clicked on My Account Link***");
			
			hp.clicklogin();
			logger.info("**clicked on login Link***");
			
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(email);
			lp.setpassword(pwd);
			lp.clickLogin();
			
			MyAccountPage mp=new MyAccountPage(driver);
			boolean targetPage=mp.ismyaccountPageExist();
			
			if(exp.equalsIgnoreCase("valid")) {
				if(targetPage==true) {
					mp.clicklogout();
					Assert.assertTrue(true);
				}
				else {
					Assert.assertTrue(false);
				}
			}
			
			if(exp.equalsIgnoreCase("Invalid")) {
				if(targetPage==true) {
					mp.clicklogout();
					Assert.assertTrue(false);
				}
				else {
					Assert.assertTrue(true);
				}
			}
			}catch(Exception e) {
				Assert.fail();
			}
			logger.info("***Finished TC003***");
	}
}
