package popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemoSite {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(1500);
		driver.findElement(By.partialLinkText("Alert with OK & Cancel")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".btn.btn-primary")).click();
		Alert alt = driver.switchTo().alert();
		//alt.accept();
		alt.dismiss();
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("Alert with Textbox")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".btn.btn-info")).click();
		alt.sendKeys("Naman");
		Thread.sleep(1500);
		alt.dismiss();
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Alert with OK ")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".btn.btn-danger")).click();
		alt.dismiss();

	}

}
