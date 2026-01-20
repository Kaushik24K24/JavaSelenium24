package ActionClassAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MyntraHover {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(1500);
        Actions act = new Actions(driver);
        List<WebElement> elements = driver.findElements(By.xpath("//a[@data-type='navElements']"));
        for(WebElement web: elements) {
        	act.moveToElement(web).perform();
        	Thread.sleep(2000);
        }
        driver.close();
	}

}
