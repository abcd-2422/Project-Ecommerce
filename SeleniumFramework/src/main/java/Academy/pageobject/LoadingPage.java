package Academy.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abcacadamy.AbstractComponets.AbstractComponet;

public class LoadingPage extends AbstractComponet{

	WebDriver driver;
	public LoadingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;		
		PageFactory.initElements(driver,this); // this connect to the standalone 
	}
	// WebElement userEmails = driver.findelement(By.id("userEmail")); instaded of writing this written like below
	
	@FindBy(id="userEmail")
	WebElement userEmails;
	@FindBy(id="userPassword")
	WebElement password;
	@FindBy(id="login")
	WebElement submit;
	@FindBy(id="toast-container")
	WebElement errorMessage;
	
	public void Login(String email,String passwords) {
		userEmails.sendKeys(email);
		password.sendKeys(passwords);
		submit.click();
	}
	public void OpenURL() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	public String getErrorMessage() {
		WaitingFordisappear(errorMessage);
		return errorMessage.getText();
	}

}
