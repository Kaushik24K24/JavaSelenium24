package Assignment;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("Digital downloads")).click();
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("products-orderby"));
		Select select = new Select(singleSelect);
		List<WebElement> webOption = select.getOptions();
		int j=0;
		for(WebElement web: webOption) {
			 singleSelect = driver.findElement(By.id("products-orderby"));
		 select = new Select(singleSelect);
		 select.selectByIndex(j++);
		 Thread.sleep(1500);
		}
		
//		for(int i=1;i<webOption.size();i++) {
//			select.selectByIndex(i);
//			Thread.sleep(1500);
//			driver.navigate().back();
//			Thread.sleep(1000);
//		}
		driver.close();
	}

}
