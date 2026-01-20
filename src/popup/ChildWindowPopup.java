package popup;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ChildWindowPopup {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		String dwsHandle = driver.getWindowHandle();
//		System.out.println(dwsHandle);
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
//		Thread.sleep(2000);
//		Set<String> childs = driver.getWindowHandles();
//		System.out.println(childs);
//		String Handle = driver.getWindowHandle();
//		System.out.println(Handle);
		driver.get("https://demoqa.com/browser-windows");
		Thread.sleep(1500);
		String handle = driver.getWindowHandle();
		System.out.println(handle);
		driver.findElement(By.id("tabButton")).click();
		Thread.sleep(1500);
		Set<String> childs = driver.getWindowHandles();
		for(String str:childs) {
			driver.switchTo().window(str);
			Thread.sleep(1500);
		}
		System.out.println(driver.findElement(By.id("sampleHeading")).getText());
	}
}