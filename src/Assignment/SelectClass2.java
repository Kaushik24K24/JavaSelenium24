package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectClass2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(1000);
     	driver.findElement(By.id("Email")).sendKeys("kaushik24k24@gmail.com");
     	driver.findElement(By.id("Password")).sendKeys("Kaushik24");
     	driver.findElement(By.className("login-button")).click();
     	Thread.sleep(1000);
     	driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
     	List<WebElement> product = driver.findElements(By.xpath("//input[@value='Add to cart']"));
        for(WebElement web : product) {
        	web.click();
        	Thread.sleep(1500);
        }     	

	}

}
