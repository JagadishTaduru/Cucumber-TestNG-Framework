package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import factory.DriverFactory;
import factory.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	
	@Before
	public static void setup() {
		DriverManager.initDriver("chrome");	
	}
	
	@After
	public static void teardown(Scenario scenario) {
		
		if (scenario.isFailed()) {
	        byte[] screenshot = ((TakesScreenshot) 
	              DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
	        scenario.attach(screenshot, "image/png", "Failed Screen");
	    }
		
		
		DriverFactory.getDriver().quit();
		DriverFactory.unloadDriver();
		
	}
	
}
