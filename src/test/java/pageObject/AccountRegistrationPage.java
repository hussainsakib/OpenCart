package pageObject;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage {

  
	
	
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		//wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
		
	
	
	@FindBy(id="input-firstname")
	WebElement txtFirstName;
	
	
	@FindBy(id="input-lastname")
	WebElement txtLastName;
	
	
	@FindBy(id="input-email")
	WebElement txtEmail;
	
	@FindBy(id="input-telephone")
	WebElement telephone;
	
	@FindBy(id="input-password")
	WebElement txtPassword;
	
	@FindBy(id="input-confirm")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkAgree;
	
	@FindBy(xpath="//div//input[@value='Continue']")
	WebElement btnRegister;
	
	
   public void txtFirstName(String fName) {
		
		txtFirstName.sendKeys(fName);
	}
	
   public void txtLastName(String lName) {
	
	txtLastName.sendKeys(lName);
}
   
   public void txtEmail(String email) {
		
		txtEmail.sendKeys(email);
	}
   
   public void Telephone(String num) {
	   
	   telephone.sendKeys(num);
	   
   }
   
public void password(String password){
	
    txtPassword.sendKeys(password);
    
}

public void confirmPassword(String password){
	
    txtConfirmPassword.sendKeys(password);
    
}




public void chkAgree() {
	
	chkAgree.click();
	
	//wait.until(ExpectedConditions.elementToBeClickable(chkAgree)).click();


	/*JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();", chkAgree);
	*/
}



public void Register(){
	
	btnRegister.click();

	/*
	alternative solutions
	 
	btnRegister.submit();
	
	Actions action = new Actions(driver);
	action.moveToElement(btnRegister).click().perform();
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();", btnRegister);
	
	*/
	//wait.until(ExpectedConditions.elementToBeClickable(btnRegister)).click();
	
}



	
	
	
	
	
	

}

