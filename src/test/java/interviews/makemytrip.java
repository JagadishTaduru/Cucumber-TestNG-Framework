package interviews;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class makemytrip {

	WebDriver driver;
	WebDriverWait wait;
	
	public static void main(String[] args) throws Exception {
		makemytrip test = new makemytrip();
		test.flightfares();
	}
	
	public void flightfares() throws Exception {
		String month = "Dec";
		int date = 14;
		
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='commonModal__close']"))).click();
		//driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();//close popup
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[text()='Flights'])[1]"))).click();
		//driver.findElement(By.xpath("//span[text()='Flights'][1]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Departure']"))).click();
		//driver.findElement(By.xpath("//span[text()='Departure']")).click(); //click on departure
		wait.until(ExpectedConditions.presenceOfElementLocated
				(By.xpath("//*[contains(@aria-label,'" + month + "')][.//p[text()='" + date + "']]//p")));
		List<WebElement> dateAndFare = driver.findElements
				(By.xpath("//*[contains(@aria-label,'" + month + "')][.//p[text()='" + date + "']]//p"));
		String selectedDate = dateAndFare.get(0).getText();
		String selectedFare = dateAndFare.get(1).getText();
	System.out.println("On this date " + selectedDate + " and fare is " + selectedFare);
	driver.quit();
	}
		
	
}
