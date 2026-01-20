package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetElementMethod {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
//		WebElement searchFeild = driver.findElement(By.tagName("input"));
//		WebElement search = driver.findElement(By.className("search-box-button"));
//		searchFeild.sendKeys("Phone");
		//search.click();
		WebElement register = driver.findElement(By.className("ico-register"));
		register.click();
		Thread.sleep(3000);
		driver.close();
	}

}
