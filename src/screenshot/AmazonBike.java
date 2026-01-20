package screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonBike {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String local = LocalDateTime.now().toString().replace(':', '-');
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.className("a-button-text")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Bike");
		driver.findElement(By.id("nav-search-submit-text")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;

		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\Java_Selenium\\com.crm.SeleniumE5\\src\\ss\\bike"+local+".png");
		
		org.openqa.selenium.io.FileHandler.copy(from, to);
        driver.close();
	}

}
