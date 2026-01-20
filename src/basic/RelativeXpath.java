package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//byAttribute();
		//byTextFunction();
		//byContainsFunction();
		//byGroupOfIndex();
		byIndependent();

	}

	
	private static void byIndependent() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		//WebElement laptop = driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../../div[3]/div/span"));
		WebElement laptop = driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../following-sibling::div[3]/div/span"));
		System.out.print(laptop.getText());
		Thread.sleep(2000);
		driver.close();
		
	}


	private static void byGroupOfIndex() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@name='pollanswers-1'])[4]")).click();
		Thread.sleep(2000);
		driver.close();
		
	}


	private static void byContainsFunction() throws InterruptedException {
     	ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(1000);
//        driver.findElement(By.xpath("//a[contains(text(),'Apparel & Shoes')]")).click();
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
		Thread.sleep(2000);
		driver.close();
	}


	private static void byTextFunction() throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		//WebElement poll = driver.findElement(By.xpath("//strong[text()='Community poll']"));
		 driver.findElement(By.xpath("//a[contains(text(),'Apparel & Shoes')]")).click();
		//System.out.print(poll.getText());
		Thread.sleep(1000);
		driver.close();
		
	}
	public static void byAttribute() throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//label[@for='pollanswers-1']")).click();
		Thread.sleep(2000);
		driver.close();
	}

}
