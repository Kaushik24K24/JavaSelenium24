package ActionClassAssignment;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(1500);
		

		WebElement target = driver.findElement(By.id("droparea"));
		List<WebElement> web = driver.findElements(By.xpath("//img[@draggable='true']"));
		Random r = new Random();
		Actions act = new Actions(driver);
		int node=0,angular=0,mongo=0;
		for (int i = 0; i <9; i++) {
			int num = r.nextInt(0,3);
			String ele=web.get(num).getAttribute("id");
			act.dragAndDrop(web.get(num), target).perform();
			Thread.sleep(1500);
			
			if(ele.equals("node")) {node++;}
			else if(ele.equals("angular")) {angular++;}
			else {mongo++;}
		}
		System.out.println("node : "+ node);
		System.out.println("angular : "+ angular);
		System.out.println("mongo : "+ mongo);
		driver.close();


	}

}
