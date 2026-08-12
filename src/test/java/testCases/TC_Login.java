package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LandingPage;
import pageObject.LoginPage;
import testBase.BaseClass;

public class TC_Login extends BaseClass {
	
	@Test(groups={"Sanity","Master"})
	public void login() throws InterruptedException {
	
    logger.info("on the homepage");
		
	HomePage hm=new HomePage(driver);
	hm.myAccount();
	logger.info("clicked on myaccount");
	hm.login();
	logger.info("clicked on Login");
	
	LoginPage lp=new LoginPage(driver);
	lp.Email(p.getProperty("Email"));
	logger.info("filled email");
	lp.Pass(p.getProperty("Password"));
	logger.info("filled password");
	Thread.sleep(3000);
	lp.Login();
	logger.info("clicked on login");
	
	LandingPage landing= new LandingPage(driver);
	Assert.assertEquals(landing.myAccountIsExits(), true);
	
	}
	}
