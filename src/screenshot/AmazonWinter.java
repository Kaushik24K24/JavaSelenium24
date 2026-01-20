package screenshot;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonWinter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.className("a-button-text")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("winter clothes for men");
		driver.findElement(By.id("nav-search-submit-text")).click();
		List<WebElement> title = driver.findElements(By.xpath("//div[@data-cy='title-recipe']/a/h2/span"));
		int i=1;
		for(WebElement ele: title) 
			System.out.println(i++ +". " +ele.getText());
		
		driver.close();

	}

}
