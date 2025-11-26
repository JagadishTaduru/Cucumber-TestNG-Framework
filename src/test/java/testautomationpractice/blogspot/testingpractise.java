package testautomationpractice.blogspot;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class testingpractise {
	
	 
	
	
	public static void main (String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		
//		//Date selector
//		//String day ="monday";
//		WebElement SelectedDay = driver.findElement(By.xpath("//label[@for='monday']"));
//		SelectedDay.click();
//		System.out.println(SelectedDay.getText());
		
		
		//static table get bookname by price
		//String bookPrice = "300";
//		List<WebElement> staticBooks =driver.findElements(By.xpath("//td[text()='300']/preceding-sibling::td[3]"));
//		for(WebElement bookName : staticBooks) {
//			System.out.println(bookName.getText());
//		}
		
		/// Dynamic XPath logic explanation:
		// 1. Locate the row where the first <td> (Name column) matches the browser.
		// 2. Dynamically find which column index belongs to "Memory (MB)" by:
//		      - selecting its <th> header
//		      - counting all preceding <th> headers (gives column position - 1)
//		      - adding +1 to get the exact <td> index in that row
		// 3. This makes the locator fully stable even when columns or rows shuffle on every refresh.
		//WebElement dynamicMemory= driver.findElement(By.xpath("//table[@id='taskTable']//tr[td[1]='Internet Explorer']//td[count(//table[@id='taskTable']//th[text()='Memory (MB)']/preceding-sibling::th)+1]"));
//		
		//Date Picker 1 and 2
//		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
//		WebElement datePick1 = driver.findElement(By.xpath("//td[@data-month='10' and @data-year='2025']/a[@data-date='25']"));
//		datePick1.click();
//		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
//		WebElement datePick2 = driver.findElement(By.xpath("//td[@data-month='10' and @data-year='2025']/a[@data-date='29']"));
//		datePick2.click();
//		
//		//Date Picker 3: (Select a Date Range)
//		WebElement start = driver.findElement(By.xpath("//input[@id='start-date']"));
//		WebElement end = driver.findElement(By.xpath("//input[@id='end-date']"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].value='2025-11-26';",start);
//		js.executeScript("arguments[0].value='2025-11-28';",end);
//		driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
//		WebElement result = driver.findElement(By.xpath("//div[@id='result']"));
		
//		WebElement minRange = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]"));
//		WebElement maxRange = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'][2]"));
//		WebElement sliderRange = driver.findElement(By.xpath("//div[@id='slider-range']"));
//		
//	int width = sliderRange.getSize().getWidth();
//	System.out.println(width);
//		
//	int actualMin = 75;      
//	int actualMax = 300;
//		int expectedMin = 200;
//		int expectedMax = 499;
//       int totalRange = 500;         
//        int currentMin = (actualMin * width) / totalRange;        int currentMax = (actualMax * width) / totalRange;
//       int targetMin = (expectedMin * width) / totalRange;
//        int targetMax = (expectedMax * width) / totalRange;
//        
//        int moveMinBy = targetMin - currentMin;  
//        int moveMaxBy = targetMax - currentMax;
//
//        Actions act = new Actions(driver);
//
//        act.dragAndDropBy(minRange, moveMinBy, 0).perform();
//        act.dragAndDropBy(maxRange, moveMaxBy, 0).perform();
		
		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("$(arguments[0]).slider('values', 0, " + expectedMin + ");", sliderRange);
//		js.executeScript("$(arguments[0]).slider('values', 1, " + expectedMax + ");", sliderRange);
		
		// XPath for pagination buttons
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@class='pagination']/li/a"));

		// Loop through each page
		for (int i = 0; i < pages.size(); i++) {

		    // Re-locate (DOM refreshes on each click)
		    pages = driver.findElements(By.xpath("//ul[@class='pagination']/li/a"));

		    // Click page number
		    WebElement page = pages.get(i);
		    System.out.println(page.getText());
		    page.click();
		}
		//to get list of row details
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));

	    for (WebElement row : rows) {
	        String id = row.findElement(By.xpath("./td[1]")).getText();
	        String name = row.findElement(By.xpath("./td[2]")).getText();
	        String price = row.findElement(By.xpath("./td[3]")).getText();

	        System.out.println(id + " | " + name + " | " + price);
	        }
	    //to get single row details from any page
	    driver.findElement(By.xpath("//ul[@class='pagination']//a[text()='2']")).click();
	    

	    // Row 3 of Page 2
	    WebElement row3 = driver.findElement(By.xpath("//table//tbody/tr[3]"));

	    // Extract columns
	    String id = row3.findElement(By.xpath("./td[1]")).getText();
	    String name = row3.findElement(By.xpath("./td[2]")).getText();
	    String price = row3.findElement(By.xpath("./td[3]")).getText();

	    // Click checkbox
	    row3.findElement(By.xpath("./td[4]//input")).click();
		}
	
}

	