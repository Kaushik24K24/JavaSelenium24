import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(1500);
		Actions act = new Actions(driver);
		WebElement genz = driver.findElement(By.xpath("//a[@data-group='genz']"));
		WebElement sweat = driver.findElement(By.linkText("Sweaters Under ₹899"));
		act.moveToElement(genz).click(sweat).perform();
		//dElement(By.partialLinkText("Sweaters Under ₹899")).click();
		Thread.sleep(2000);
		Thread.sleep(1500);
		driver.close();

	}

}
