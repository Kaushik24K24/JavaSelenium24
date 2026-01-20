import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UitlityClass.BaseClass;

public class Work3 extends BaseClass{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		preCondition();
		login();
		driver.findElement(By.partialLinkText("Books")).click();
		List<WebElement> products = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for(WebElement web: products) {
			web.click();
		}
		driver.findElement(By.linkText("shopping cart")).click();
		 List<WebElement> price = driver.findElements(By.className("product-subtotal"));
//		 WebElement high = price.getFirst();
//		for(WebElement web:price) {
//			if(web)
//		}

	}

}
