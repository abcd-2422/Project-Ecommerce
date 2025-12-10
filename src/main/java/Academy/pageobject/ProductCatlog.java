package Academy.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abcacadamy.AbstractComponets.AbstractComponet;

public class ProductCatlog extends AbstractComponet{

	WebDriver driver;
	public ProductCatlog(WebDriver driver) {
		super(driver);
		this.driver=driver;		
		PageFactory.initElements(driver,this); // this connect to the standalone 
	}
	//List<WebElement> Products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".mb-3")
	List<WebElement> Products;
	@FindBy(css=".ng-animating")
	WebElement spinner;
	By PageLoading = By.cssSelector(".mb-3"); // dont have direct by locaters and same for below also
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMassage = By.cssSelector("#toast-container");
	public List<WebElement> ProductList() {
		WaitingForAppear(PageLoading);	
		return Products;
	}
	public WebElement getProductName(String ProductName) {
		WebElement items=ProductList().stream().
				filter(Product->Product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
	     return items;
	}
	public void addProductToCart(String ProductName) {
		WebElement item = getProductName(ProductName);
		   item .findElement(addToCart).click();
		   WaitingForAppear(toastMassage);
		   WaitingFordisappear(spinner);
	}

}
