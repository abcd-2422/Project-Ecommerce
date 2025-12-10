package abcacadamy.AbstractComponets;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponet {
	WebDriver driver;
	public AbstractComponet(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy (css=".totalRow button")
	WebElement ClickOnCard;
	
	public void WaitingForAppear(By waiting) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		wait.until(ExpectedConditions.visibilityOfElementLocated(waiting));
	}
	public void WaitingForWebElementForAppear(WebElement waiting) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		wait.until(ExpectedConditions.visibilityOf(waiting));
	}
	
	public void WaitingFordisappear(WebElement els) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(els));
	}
	public void goToCard() {
		ClickOnCard.click();
		
	}

}
