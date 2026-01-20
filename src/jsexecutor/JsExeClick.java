package jsexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsExeClick {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://signon.oracle.com/signin";
		WebDriver driver = new ChromeDriver();
		
	driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/in/java/technologies/downloads/");
		Thread.sleep(1500);
		WebElement link = driver.findElement(By.linkText("jdk-17.0.17_linux-x64_bin.rpm"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(false);", link);
		link.click();
		Thread.sleep(1500);
		WebElement button = driver.findElement(By.linkText("Download jdk-17.0.17_linux-x64_bin.rpm"));
		js.executeScript("arguments[0].click()", button);
		Thread.sleep(3000);
		if(driver.getCurrentUrl().equals(url)) {
			System.out.println("Verification is scuccesfull");
		}else {
			System.out.println("Verification is failed");
		}
		driver.quit();
		

	}

}
