package popupAssignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyName {

	public static void main(String[] args) throws Exception {
		String name = "Naman";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(1500);
		driver.findElement(By.partialLinkText("Alert with Textbox")).click();
		Thread.sleep(1500);
		driver.findElement(By.cssSelector(".btn.btn-info")).click();
		Alert alt = driver.switchTo().alert();
		alt.sendKeys(name);
		Thread.sleep(1500);
		alt.accept();
		Thread.sleep(1000);
		String res = driver.findElement(By.id("demo1")).getText();
		if(res.contains(name)) {
			System.out.print(res);
			driver.close();
		}else {
			driver.close();
			throw new Exception("Not present error");
		}

	}

}
