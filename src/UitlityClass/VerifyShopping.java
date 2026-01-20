package UitlityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class VerifyShopping extends BaseClass {

	public static void main(String[] args) throws Exception {
		preCondition();
		login();
		WebElement element = driver.findElement(By.className("ico-cart"));
		if(element.isEnabled()) {
			System.out.println("It is enabled");
			element.click();
			Thread.sleep(1500);
			
		}else {
			System.out.println("it is disabled");
			logout();
			preCondition2();
			throw new Exception("it is disabled");
		}
		logout();
		preCondition2();

	}

}
