package screenshot;


import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class HoverToFashion {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		Actions act = new Actions(driver);
		WebElement hover=  driver.findElement(By.xpath("//span[text()='Fashion']"));
		act.moveToElement(hover).perform();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\\\Users\\Java_Selenium\\com.crm.SeleniumE5\\src\\ss\\hover.png");
		FileHandler.copy(from, to);
		Thread.sleep(2000);
		driver.close();

	}

}
