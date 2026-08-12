package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LandingPage;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC001_LoginDDT extends BaseClass {
	
	@Test(dataProvider="loginData", dataProviderClass=DataProviders.class, groups=("dataDriven"))
	public void loginDDT(String Email, String Pass, String exp) {
		try {
		HomePage hm= new HomePage(driver);
		hm.myAccount();
		hm.login();
		
		LoginPage lp=new LoginPage(driver);
		lp.Email(Email);
		lp.Pass(Pass);
		lp.Login();
		
		LandingPage ln= new LandingPage(driver);
		boolean targetPage=ln.myAccountIsExits();
		
		if(exp.equalsIgnoreCase("valid")) {
			
			if(targetPage==true) {
				
				Assert.assertTrue(true);
				ln.logout();
			}
			else {
				Assert.assertTrue(false);
			}
		}
		else {
			
			if(targetPage==true) {
				
				ln.logout();
				Assert.assertTrue(false);
				
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e) {
			
			Assert.fail();
		}
		
		
		
	}

}
