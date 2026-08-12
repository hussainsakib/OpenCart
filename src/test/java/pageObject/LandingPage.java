package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class LandingPage extends BasePage{
	
	public LandingPage(WebDriver driver) {
		
		super(driver);
	}
	
	@FindBy(xpath="//div[@id='content']/h2")
	WebElement myAccount;
	
	@FindBy(xpath="//div[@class='list-group']//a[text()='Logout']")
	WebElement btnLogout;
	
		
		public boolean myAccountIsExits() {
	       try
			{
			return myAccount.isDisplayed();
			}
			catch(Exception e) {
				
				return false;
			}
		}
		 public void logout() {
	    	   
	    	   btnLogout.click();
	       }
}
