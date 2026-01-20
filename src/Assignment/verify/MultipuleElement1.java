package Assignment.verify;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipuleElement1 {

	public static void main(String[] args) throws InterruptedException {
		String rss_url ="https://demowebshop.tricentis.com/news/rss/1";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		List<WebElement> follow = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		for (WebElement webElement : follow) {
			String actual_url = driver.getCurrentUrl();
			if(actual_url.equals(rss_url))
				driver.navigate().back();
			webElement.click();
			Thread.sleep(2000);
			
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
