package Assignment.verify;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipuleElement2 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		driver.findElement(By.partialLinkText("Digital downloads")).click();
		Thread.sleep(2000);
		List<WebElement> cart = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		
		for (WebElement webElement : cart) {
			webElement.click();
			Thread.sleep(1000);
		}
		Thread.sleep(1500);
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("add-to-cart-button-5")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.className("ico-cart")).click();
		
		List<WebElement> price = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		List<Double> price2 = new ArrayList<>();
		for (WebElement webElement : price) {
			Double a = Double.parseDouble(webElement.getText());
		    price2.add(a);	
		}
		
		Double max=Collections.max(price2);
		
		driver.findElement(By.xpath("//span[contains(text(),'"+max+"')]/../../td[1]/input")).click();
		
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.xpath("//span[contains(text(),'"+max+"')]"));
			throw new ArithmeticException("fail to remove Element");
		}catch(NoSuchElementException e){
			System.out.println("Max price element Successfully removed");
		}
		finally {driver.close();}
		

	}

}
