package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		
		super(driver);
	}
	
	@FindBy(id="input-email")
	WebElement txtEmail;
	
	@FindBy(id="input-password")
	WebElement txtPassword;
	
	@FindBy(css="input.btn")
	WebElement btnLogin;
	
	public void Email(String email) {
		
		txtEmail.sendKeys(email);
	}
	
   public void Pass(String pass) {
		
		txtPassword.sendKeys(pass);
	}
	
   public void Login() {
	   
	   btnLogin.click();
   }

}
