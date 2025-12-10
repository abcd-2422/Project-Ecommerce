package Academy.pageobject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abcacadamy.AbstractComponets.AbstractComponet;

public class CartPage extends AbstractComponet{

	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css=".cartSection h3")
	private List<WebElement> CartItem;
	
	@FindBy (css=".totalRow button")
	WebElement clickOnbutton;
	
	
	public boolean IteamsInCard(String ProductName) {
		boolean match = CartItem.stream().anyMatch(SelectItem->SelectItem.getText().equalsIgnoreCase(ProductName));	
		  return match;	
	}
    public CheckOutPage checkout() {
    	clickOnbutton.click();
    	return CheckOutPage(driver);
    }
}
