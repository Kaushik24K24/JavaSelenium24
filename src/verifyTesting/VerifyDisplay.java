package verifyTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyDisplay {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		//WebElement register = driver.findElement(By.className("ico-register"));
		WebElement register = driver.findElement(By.linkText("Facebook"));
		if(register.isDisplayed()) {
			register.click();
			System.out.println("PASS");
			Thread.sleep(1500);
			driver.close();
		}else {
			driver.close();
			throw new Exception("Fail");
		}
	}

}
