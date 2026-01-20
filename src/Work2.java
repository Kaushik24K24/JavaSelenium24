import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import UitlityClass.BaseClass;

public class Work2 extends BaseClass{

	public static void main(String[] args) throws Exception {
		preCondition();
		driver.findElement(By.partialLinkText("Jewelry")).click();
		driver.findElement(By.xpath("//a[text()='Create Your Own Jewelry']/../../div[3]/div[2]/input")).click();
		WebElement prop = driver.findElement(By.id("product_attribute_71_9_15"));
		Select sel = new Select(prop);
		sel.selectByValue("47");
		driver.findElement(By.id("product_attribute_71_10_16")).sendKeys("50");
		driver.findElement(By.id("product_attribute_71_11_17_49")).click();
		WebElement qant = driver.findElement(By.id("addtocart_71_EnteredQuantity"));
		qant.clear();
		qant.sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-71")).click();
		driver.findElement(By.linkText("shopping cart")).click();
		Thread.sleep(1500);
		
		List<WebElement> ele = driver.findElements(By.linkText("Create Your Own Jewelry"));
		if(ele.isEmpty()) {
			preCondition2();
			throw new Exception("failed to add");
		}else {
			System.out.println("succesfully added");
			preCondition2();
		}

	}

}
