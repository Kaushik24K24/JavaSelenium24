package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookRelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
		Thread.sleep(2000);
		
        driver.findElement(By.name("firstname")).sendKeys("Naman");
        driver.findElement(By.name("lastname")).sendKeys("Kaushik");
       // driver.findElement(By.xpath("//select[@id='day']")).click();
        driver.findElement(By.xpath("//option[@value='24']")).click();
        Thread.sleep(2000);
       // driver.findElement(By.xpath("//select[@id='month']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//select[@id='month']/option[@value='9']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//select[@id='year']")).click();
        driver.findElement(By.xpath("//option[@value='2001']")).click();
        driver.findElement(By.xpath("//label[text()='Male']/input")).click();
        driver.findElement(By.name("reg_email__")).sendKeys("Kaushik24K24@gamil.com");
        driver.findElement(By.name("reg_passwd__")).sendKeys("Kaushik24");
        Thread.sleep(3000);
      //  driver.close();
        
        
	}

}
