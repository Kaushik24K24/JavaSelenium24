package verifyTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyWebElement {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
  		Thread.sleep(1000);
  		try {
  		driver.findElement(By.xpath("//strong[text()='Community Poll']"));
  		System.out.print("Pass");
  		}catch(Exception e) {
  			throw new Exception("Fail");
  		}finally {
			driver.close();
		}
	}

}
