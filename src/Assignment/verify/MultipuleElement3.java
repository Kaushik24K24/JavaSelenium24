package Assignment.verify;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipuleElement3 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		driver.findElement(By.partialLinkText("Gift Cards")).click();
		Thread.sleep(2000);
		List<WebElement> product = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		int i=1;
		for (WebElement webElement : product) {
			webElement.click();
			Thread.sleep(2000);
			driver.findElement(By.id("giftcard_"+i+"_RecipientName")).sendKeys("Naman");
			driver.findElement(By.id("giftcard_"+i+"_RecipientEmail")).sendKeys("Naman@gmail.com");
			driver.findElement(By.id("giftcard_"+i+"_SenderName")).sendKeys("Koushik");
			driver.findElement(By.id("giftcard_"+i+"_SenderEmail")).sendKeys("Koushik@gmail.com");
			driver.findElement(By.id("giftcard_"+i+"_Message")).sendKeys("Hie How Are you");
			driver.findElement(By.id("add-to-cart-button-"+i)).click();
			Thread.sleep(1000);
			driver.navigate().back();
			i++;
		}
		driver.findElement(By.className("ico-cart")).click();
		Thread.sleep(1000);
		driver.close();
	}

}
