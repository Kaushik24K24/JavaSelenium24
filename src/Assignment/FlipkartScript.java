package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartScript {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
	//	driver.close();
		Thread.sleep(1000);
		//driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		driver.close();
	}

}
