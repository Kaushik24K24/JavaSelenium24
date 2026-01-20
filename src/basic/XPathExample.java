package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        for(int i =1;i<=4;i++) {
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[2]/ul/li["+i+"]/a")).click();
		//driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li["+ i+"]/a")).click();
          }
        Thread.sleep(2000);
        driver.close();
	}
	

}
