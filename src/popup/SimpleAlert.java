package popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import UitlityClass.BaseClass;

public class SimpleAlert extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		preCondition();
		Thread.sleep(1500);
		
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(1500);
		Alert alt = driver.switchTo().alert();
		alt.accept();
		driver.close();
		
	}

}
