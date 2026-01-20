package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardAction {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1500);
		act.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1500);
		act.keyDown(Keys.ARROW_DOWN).perform();
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.id("small-searchterms"));
		act.sendKeys(search, "Mobile").perform();
		Thread.sleep(2000);
		driver.close();

	}

}
