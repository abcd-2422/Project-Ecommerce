package Academy.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import abcacadamy.AbstractComponets.AbstractComponet;

public class confirmation extends AbstractComponet {
	WebDriver driver;
	public confirmation(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void 
}
