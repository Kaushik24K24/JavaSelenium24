package screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementSS {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String local = LocalDateTime.now().toString().replace(':', '-');
		String name = "search"+local;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement search = driver.findElement(By.xpath("//div[@class='search-box']"));
		File from=search.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\Java_Selenium\\com.crm.SeleniumE5\\src\\ss\\"+name+".png");
		FileHandler.copy(from, to);
		driver.close();

	}

}
