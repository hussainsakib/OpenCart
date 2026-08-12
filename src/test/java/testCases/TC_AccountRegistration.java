package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC_AccountRegistration extends BaseClass {

	
	
	
	@Test(groups= {"Regression","Master"})
	public void verifyAccountRegister()  {
		logger.info("landed to homepage");
		HomePage hm= new HomePage(driver);
		logger.info("clicking on my account");
		hm.myAccount();
		hm.clickRegister();
		logger.info("On register page");
		AccountRegistrationPage register = new AccountRegistrationPage(driver);
		//register.txtUserName("SameerHussain2");
		register.txtFirstName(randomString());
		register.txtLastName(randomString());
		register.txtEmail(randomString()+"@gmail.com");
		register.Telephone(randomNumber());
		
		String pass=randomString();
		
		register.password(pass);
		register.confirmPassword(pass);
		System.out.println(driver.getCurrentUrl());
		register.chkAgree();
		//Thread.sleep(10000);
		register.Register();
		logger.info("Registration successful");
		
	}
	
	
	
}
