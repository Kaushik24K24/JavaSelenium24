package verifyTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyOnWebElement {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		//WebElement excellent = driver.findElement(By.id("newsletter-subscribe-button"));

//		if(excellent.isEnabled()) {
//			System.out.println("Execllent radio is enabled");
//			excellent.click();
//			System.out.println("Pass");
//		}else {
//			driver.close();
//			throw new Exception("Excellent Radio button is not enabled and testScript fail");
//		}
//		driver.close();
		
		excellent.click();
		if(excellent.isSelected()) {
			System.out.println("Working correct");
			System.out.println("Pass");
		}else {
			System.out.println("Failed to Selected");
			driver.close();
			throw new Exception("Fail");
		}
		driver.close();

	}

}
