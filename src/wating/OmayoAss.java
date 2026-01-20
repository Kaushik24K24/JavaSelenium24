package wating;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayoAss {

	public static void main(String[] args) {
		String face = "https://www.facebook.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://omayo.blogspot.com/");
		
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		driver.findElement(By.className("dropdown")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Facebook")));
		WebElement facebook = driver.findElement(By.linkText("Facebook"));
		act.keyDown(Keys.CONTROL).click(facebook).perform();
	    String parent = driver.getWindowHandle();
	    Set<String> childs = driver.getWindowHandles();
	    
	    for(String url : childs) {
	    	driver.switchTo().window(url);
	    	if(driver.getCurrentUrl().equals(face)) {
	    		driver.findElement(By.partialLinkText("Create new account")).click();
	    	}
	    }
		driver.switchTo().window(parent);
		driver.navigate().refresh();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton")));
		driver.findElement(By.id("timerButton")).click();
	
		Alert alt = driver.switchTo().alert();
		System.out.println();
		alt.accept();
		
		driver.quit();
	}

}
