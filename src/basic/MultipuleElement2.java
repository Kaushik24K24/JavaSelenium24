package basic;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipuleElement2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
//		for (WebElement webElement : links) {
//			webElement.click();
//			Thread.sleep(1500);
//			driver.navigate().back();
//		}
		for (int i = 0; i < links.size(); i++) {
			links.get(i).click();
			Thread.sleep(1500);
			links = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		}
		
		driver.close();
	}

}
