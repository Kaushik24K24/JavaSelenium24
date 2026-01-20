package basic;

import java.net.SocketException;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Laptop");
		driver.findElement(By.cssSelector(".button-1.wsearch-box-button")).click();
//		driver.findElement(By.cssSelector("input[type='submit']")).click();
		Thread.sleep(3000);;
		driver.close();
	}

}
