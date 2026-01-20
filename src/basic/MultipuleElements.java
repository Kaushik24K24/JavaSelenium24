package basic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipuleElements {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		List<WebElement> poll=driver.findElements(By.name("pollanswers-1"));
		for (WebElement webElement : poll) {
			webElement.click();
			Thread.sleep(1500);
		}
		driver.close();
	}

}
