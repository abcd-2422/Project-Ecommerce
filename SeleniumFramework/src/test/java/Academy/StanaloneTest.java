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

import Academy.pageobject.LoadingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StanaloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        String  ProductName = "ADIDAS ORIGINAL";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("cdef@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Rahul@12345");
		LoadingPage p = new LoadingPage(driver); // object created for POM 
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> Products = driver.findElements(By.cssSelector(".mb-3"));
	    WebElement items=	Products.stream().
		filter(Product->Product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
	    items.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
	    wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	    driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	    List<WebElement> CartItem = driver.findElements(By.cssSelector(".cartSection h3"));
   	    boolean Match = CartItem.stream().anyMatch(SelectItem->SelectItem.getText().equalsIgnoreCase(ProductName));
	    Assert.assertTrue(Match);
	    driver.findElement(By.cssSelector(".totalRow button")).click();
	    Actions a = new Actions(driver);
	    a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	    // wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
	    driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	    driver.findElement(By.cssSelector(".action__submit")).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
	    String ConformText =driver.findElement(By.cssSelector(".hero-primary")).getText();
	    Assert.assertTrue(ConformText.equalsIgnoreCase("Thankyou for the order"));
	    driver.close();
	   
	}

}
