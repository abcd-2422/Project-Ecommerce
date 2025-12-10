package TestComponets;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Academy.pageobject.LoadingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	WebDriver driver ;
	
	public WebDriver IntialiseBrowser() throws IOException {
		// properties class creating for global access 
		Properties pro =new Properties();
		FileInputStream sf = new FileInputStream("C:\\Users\\Chary\\eclipse-workspace\\SeleniumFramework\\src\\main\\java\\Academy\\resuorces\\GlobalData.properties");
		pro.load(sf);
		String BrowserName = pro.getProperty("chorme");
		if(BrowserName.equalsIgnoreCase("chorme")) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		}
		else if(BrowserName.equalsIgnoreCase("firebox")){
			// firebox
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
		
		}
	public String (String testCaseName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("C:\\Users\\Chary\\OneDrive\\Documents\\Selenium ScreenShots"));
		FileUtils.copyDirectory(source, file);
		return System.getProperty("C:\\Users\\Chary\\OneDrive\\Documents\\Selenium ScreenShots");
		
	}
	@BeforeMethod
	public LoadingPage launchApplication() throws IOException {
		driver = IntialiseBrowser();
		LoadingPage p = new LoadingPage(driver); // object created for POM 
		p.OpenURL();
		return p;
	}
    @AfterMethod 
    public void closeApplication() {
    	driver.close();	
    }
}
