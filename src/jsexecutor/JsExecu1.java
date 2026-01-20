package jsexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsExecu1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollTo(0,1000);");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,500);");
		WebElement ele = driver.findElement(By.id("sa"));
		js.executeScript("arguments[0].scrollIntoView(true)",ele );
		Thread.sleep(3000);
		js.executeScript("arguments[0].scrollIntoView(false)",ele );
		Thread.sleep(3000);
		driver.close();

	}

}
