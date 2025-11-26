package runner;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		
		features = {"src/test/java/cucumber/features"},
		glue = {"stepDefinitions", "hooks"},
		plugin = {"pretty", "html:target/Cucumber-Reports.html"},
		dryRun = false,
		monochrome = true
		//tags = "@home"
		)
public class TestRunner extends AbstractTestNGCucumberTests{
	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios(){
		return super.scenarios();
		
	}
	
	
	

}
