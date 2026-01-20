package popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromOption {

	public static void main(String[] args) throws Exception {
		String expected_url = "https://demowebshop.tricentis.com/register";
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");  //use headless for background running script
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1500);
		String actual_url = driver.getCurrentUrl();
		if(actual_url.equals(expected_url)) {
			System.out.println("Succesfully entered into Register Page");
		}else {
			driver.close();
			throw new Exception("Unable to enter into Register Page");
		}
		driver.close();
		

	}

}
