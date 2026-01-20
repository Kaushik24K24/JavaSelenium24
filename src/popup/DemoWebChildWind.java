package popup;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoWebChildWind {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://x.com/nopCommerce";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);

		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		
		List<WebElement> follow = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		for(WebElement web : follow) {
			act.keyDown(Keys.CONTROL).click(web).perform();
			Thread.sleep(1000);
		}
		
		Set<String> window = driver.getWindowHandles();
		for(String win : window) {
			driver.switchTo().window(win);
			String actual_url = driver.getCurrentUrl();
			
			if(actual_url.equals(url)) {
				Thread.sleep(1500);
				driver.findElement(By.xpath("//span[text()='Create account']")).click();
				Thread.sleep(1000);
			}
			Thread.sleep(1000);
			
		}
		driver.quit();
	}

}
