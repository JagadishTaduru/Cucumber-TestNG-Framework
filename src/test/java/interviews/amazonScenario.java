package interviews;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class amazonScenario {
	WebDriver driver;
	
	public void productSearchDetails() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Iphone 15");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		Thread.sleep(3000);
		String mainWindow = driver.getWindowHandle();
		WebElement searchItem = driver.findElement(By.xpath("(//div[@data-component-type='s-search-result'])[3]//a[@class='a-link-normal s-no-outline']"));
//		Actions act = new Actions(driver);
//		act.moveToElement(searchItem).click().perform();
		searchItem.click();
		Thread.sleep(3000);
		for(String DetailsWindow :driver.getWindowHandles()) {
			if(!mainWindow.equals(DetailsWindow)) {
				driver.switchTo().window(DetailsWindow);
			break;}
		}
		Thread.sleep(3000);
		WebElement About = driver.findElement(By.xpath("//h1[contains(text(),'About this item')]/following::ul[1]"));
		System.out.println(About.getText());
	}
	
	public static void main (String[] args) throws InterruptedException {
		amazonScenario obj = new amazonScenario();
		obj.productSearchDetails();
	}
}
