package Academy.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import abcacadamy.AbstractComponets.AbstractComponet;

public class CheckOutPage extends AbstractComponet {

	WebDriver driver;
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(css="[placeholder='Select Country']")
	 WebElement Country;
	@FindBy(css=".action__submit")
	 WebElement submit;
	@FindBy(xpath="//button[contains(@class,'ta-item')])[2]")
	 WebElement SelectCountry;
	By results = By.cssSelector(".ta-results");
	public void SelectCountry(String CountryNmae) {
		Actions a = new Actions(driver);
	    a.sendKeys(Country,"india").build().perform();
	    WaitingForAppear(By.cssSelector(".ta-results"));
	    SelectCountry.click();
	}
	public confirmation SumbitOrder() {
		 submit.click();
		return  new confirmation(driver);
	 }
	
}
