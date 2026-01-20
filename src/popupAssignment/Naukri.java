package popupAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Naukri {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		Thread.sleep(1500);
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("Naman");
		driver.findElement(By.id("email")).sendKeys("kaushik24k24@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Abcd123");
		driver.findElement(By.id("mobile")).sendKeys("8103581323");
		driver.findElement(By.xpath("//div[@data-val='exp']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='uploadAction']")).sendKeys("C:\\Users\\NAMAN\\Downloads\\resume (2).pdf");
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1500);
		driver.findElement(By.className("checkbox-wrap   ")).click();
	}

}
