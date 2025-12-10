package Academy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Academy.pageobject.CartPage;
import Academy.pageobject.CheckOutPage;
import Academy.pageobject.LoadingPage;
import Academy.pageobject.PageConformation;
import Academy.pageobject.ProductCatlog;
import Academy.pageobject.confirmation;
import Academy.pageobject.conformation;
import TestComponets.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class ErrorValidation extends BaseTest{

	@Test(groups= {"Errorhandling"},retryAnalyzer=Retry.class); // by using this class we can rerun failed cases need each failed case this class
	public void sumbitOrder() {
        String  ProductName = "ADIDAS ORIGINAL";
  
      LoadingPage.Login("cdef@gmail.com","Rahul@12345") ;// object created for POM 
      Assert.assertEquals("getting error"), LoadingPage.getErrorMessage());
	}
	@Test
	public void ErrorMessageForsumbitOrder() {
        String  ProductName = "ADIDAS ORIGINAL";

		LoadingPage p = new LoadingPage(driver); // object created for POM 
		p.OpenURL();
		p.Login("cdef@gmail.com", "Rahul@12345");
		ProductCatlog pd = new ProductCatlog(driver);
		List<WebElement> Products = pd.ProductList();
	    pd.addProductToCart(ProductName);
	    pd.goToCard();
	    CartPage Cp = new CartPage(driver);
	    Boolean match = Cp.IteamsInCard(ProductName);
	    Assert.assertTrue(match);
	    Cp.checkout();
	    CheckOutPage COP = CartPage.checkout();
	    COP.SelectCountry("india");
	    confirmation ConP = COP.SumbitOrder();
	    String ConformationMassage = PageConformation.verifyconformationMassage();
	    Assert.assertTrue(ConformationMassage.equalsIgnoreCase("Thankyou for the order"));   
	}
		 
	}
