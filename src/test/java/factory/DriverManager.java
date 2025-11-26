package factory;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;

public class DriverManager {
	
	public static void initDriver(String browser) {
	WebDriver driver = null;
	
	 if (browser.equalsIgnoreCase("chrome")) {
         driver = new ChromeDriver();
     } else if (browser.equalsIgnoreCase("edge")) {
         driver = new EdgeDriver();
     }
	 DriverFactory.setDriver(driver);
	 DriverFactory.getDriver().manage().window().maximize();
	}
	
	public static void quitBrowser() {
		DriverFactory.getDriver().quit();
		DriverFactory.unloadDriver();
		
	}
}
