package interviews;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class flipkartScenario {
	WebDriver driver;

	public void flipkartItem() throws InterruptedException {
	driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	WebElement electronics = driver.findElement(By.xpath("//span[contains(text(),'Electronics')]"));
	Actions elements = new Actions(driver);
	elements.moveToElement(electronics).perform();
	List<WebElement> options =driver.findElements(By.xpath("//a[contains(@class, '_1BJVlg')]"));
	WebElement camers = driver.findElement(By.xpath("//a[contains(text(),'Cameras & Accessories')]"));
	for(WebElement each :options ) {
		System.out.println(each.getText());
		if(each.equals(camers)) {
		camers.click();
		break;
	}
		
	}
	}
	
	public static void main (String[] args) throws InterruptedException {
		flipkartScenario obj = new flipkartScenario();
		obj.flipkartItem();
	}
}

