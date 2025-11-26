package interviews;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;

public class dropdownPrint {

	WebDriver driver;
	
	public void dropdown() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		WebElement MenMenu = driver.findElement(By.xpath("//a[@href='/shop/men']"));
		Actions act = new Actions(driver);
		act.moveToElement(MenMenu).perform();
		List<WebElement> MenOptions = driver.findElements(By.xpath("//div[@data-group='men']"));
		Thread.sleep(5000);
		for(WebElement DropOptions : MenOptions) {
			System.out.println(DropOptions.getText());
		}
		
		driver.quit();
	}
	
	public static void main(String[] args) throws Exception {
		dropdownPrint Dp = new dropdownPrint();
		Dp.dropdown();}
}
