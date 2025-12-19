  package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistration;
import PageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistration extends BaseClass {
	
	@Test(groups= {"Regression","Master"})
	public void verifyAcc_register() {
		
		logger.info("******Starting TC001_AccountRegistration**********");
		
		try{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("**clicked on My Account Link***");
		
		hp.clickRegister();
		logger.info("**clicked on Register Link***");
		
		
		AccountRegistration ar=new AccountRegistration(driver);
		
		//We are hard coding the values here
//		AccountRegistration ar=new AccountRegistration(driver);
//		ar.setFirstName("Virat");
//		ar.setLastName("Kohli");
//		ar.setEmail("viratkohli00088880@gmail.com");
//		ar.setTelephone("8899008899");
//		ar.setPassword("Virat@123");
//		ar.setConfirmPassword("Virat@123");
		   
		//we want to generate the random values so we are using RandomStringUtils class
		logger.info("**Providing customer details..***");
		
		ar.setFirstName(randomString().toUpperCase());
		ar.setLastName(randomString().toUpperCase());
		ar.setEmail(randomString()+"@gmail.com");
		ar.setTelephone(randomNumber());
		String password=randomAlphabeticNumeric();
		ar.setPassword(password);
		ar.setConfirmPassword(password);
		
		ar.setPrivatepolicy();
		ar.clickContinue();   
		
		logger.info("**Validating Expected Message***");
		
		String cnfrmsg=ar.getConfirmMsg();
		Assert.assertEquals(cnfrmsg, "Your Account Has Been Created!");
		}
		
		catch(Exception e) {
			logger.error("***Finished***");
		}
	}
}
