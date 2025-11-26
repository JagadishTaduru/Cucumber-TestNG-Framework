package stepDefinitions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import factory.DriverFactory;
import io.cucumber.java.en.*;

public class tableStepDef {
	WebDriver driver = DriverFactory.getDriver();
	
	@Given("I am on the testautomationpractice page")
	public void i_am_on_the_testautomationpractice_page() {
		driver.get("https://testautomationpractice.blogspot.com/");
	    
	}

	@When("I selected price and get the respective bookName on a static table")
	public void i_selected_price_and_get_the_respective_book_name_on_a_static_table() {
		List<WebElement> staticBooks =driver.findElements(By.xpath("//td[text()='300']/preceding-sibling::td[3]"));
		for(WebElement bookName : staticBooks) {
			System.out.println(bookName.getText());
		}
	}

	@Then("I am printing the bookName")
	public void i_am_printing_the_book_name() {
		System.out.println("Printed the static book name");
	    
	}

	@When("I am on the dynamic table and get the cpu usage of chrome browser")
	public void i_am_on_the_dynamic_table_and_get_the_cpu_usage_of_chrome_browser() {
		WebElement dynamicMemory= driver.findElement(By.xpath
				("//table[@id='taskTable']//tr[td[1]='Internet Explorer']//td[count(//table[@id='taskTable']//th[text()='Memory (MB)']/preceding-sibling::th)+1]"));
		System.out.println(dynamicMemory.getText());
	    
	}

	@Then("I am printing the cpu usage value")
	public void i_am_printing_the_cpu_usage_value() {
		System.out.println("Printed the dynamic browser memory value");
	}


}
