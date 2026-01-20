package Assignment.verify;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyProduct {

	public static void main(String[] args) throws Exception {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	    driver.findElement(By.linkText("Log in")).click();
     	Thread.sleep(1000);
     	driver.findElement(By.id("Email")).sendKeys("kaushik24k24@gmail.com");
     	driver.findElement(By.id("Password")).sendKeys("Kaushik24");
     	driver.findElement(By.className("login-button")).click();
     	Thread.sleep(1000);
     	driver.findElement(By.xpath("//a[contains(text(),'Build your own cheap computer')]/../following-sibling::div[3]/div[2]/input")).click();
     	Thread.sleep(1000);
     	driver.findElement(By.id("product_attribute_72_5_18_65")).click();
     	driver.findElement(By.id("product_attribute_72_6_19_91")).click();
     	driver.findElement(By.id("product_attribute_72_3_20_58")).click();
     	driver.findElement(By.id("product_attribute_72_8_30_94")).click();
     	WebElement value=driver.findElement(By.id("addtocart_72_EnteredQuantity"));
     	value.clear();
     	value.sendKeys("3");
     	driver.findElement(By.id("add-to-cart-button-72")).click();
     	Thread.sleep(1000);
     	
     	driver.findElement(By.linkText("shopping cart")).click();
     	Thread.sleep(2000);
     	try {
      		driver.findElement(By.xpath("//a[text()='Build your own cheap computer']"));
      		System.out.println("Pass");
      		System.out.println("Product is succesfully added");
      		}catch(Exception e) {
      			throw new Exception("Fail");
      		}finally {
      			driver.findElement(By.linkText("Log out")).click();
      			Thread.sleep(1000);
    			driver.close();
    		}
	}

}
