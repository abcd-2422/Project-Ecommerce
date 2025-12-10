package Academy.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abcacadamy.AbstractComponets.AbstractComponet;

public class PageConformation extends AbstractComponet{

	WebDriver driver;
	public PageConformation(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(css=".hero-primary")
	WebElement ConformationMassage;
	public String verifyconformationMassage() {
		return ConformationMassage.getText();
	}
}
