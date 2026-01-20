package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.internal.WebElementToJsonConverter;

public class GetTextMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		System.out.println(driver);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
		WebElement cart = driver.findElement(By.className("ico-cart"));
		System.out.print(cart.getText());
		WebElement poll = driver.findElement(By.linkText("Community Poll"));
		System.out.println(poll.getText());
		Thread.sleep(2000);
		driver.close();
		
		
	}

}
