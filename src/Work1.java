import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import UitlityClass.BaseClass;

public class Work1 extends BaseClass {

	public static void main(String[] args) throws Exception {
		preCondition();
		login();
		List<WebElement> links = driver.findElements(By.xpath("//ul[@class='top-menu']/li/a"));
		Actions act = new Actions(driver);
		for(WebElement web: links) {
			act.keyDown(Keys.CONTROL).click(web).perform();
			Thread.sleep(1000);
		}
		Set<String> wind = driver.getWindowHandles();
		if(links.size()==wind.size()-1) {
			System.out.print("Scussefully Completed");
			logout();
			preCondition2();
		}else {
			System.out.print("Faild to run");
			logout();
			preCondition2();
			throw new Exception("failed to open all product links");
		}

	}

}
