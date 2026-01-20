package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddCartRemove {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Naman");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("Naman@gmail.com");
		driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Koushik");
		driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("Koushik@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Hie How Are you");
		WebElement quan =driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		quan.clear();
		quan.sendKeys("2");
		Thread.sleep(1000);
		driver.findElement(By.id("add-to-cart-button-2")).click();
		//Thread.sleep(1000);
		driver.findElement(By.id("topcartlink")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);
		driver.findElement(By.tagName("a")).click();
		Thread.sleep(1000);
		driver.close();
		
	}

}
