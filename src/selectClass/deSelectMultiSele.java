package selectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class deSelectMultiSele {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("file:///C:/Users/NAMAN/Downloads/demo.html");
		Thread.sleep(1000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		
		Select sel = new Select(singleSelect);
	sel.selectByVisibleText("BMW");
		int i=0;
//		while(i>0) {
//			Thread.sleep(1000);
//			try {
//			sel.selectByIndex(i);
//			}catch(Exception e){
//				System.out.println("Last");
//				break;
//			}
//			i++;
//		}
//		Thread.sleep(1000);
//		sel.selectByIndex(2);
//		Thread.sleep(1000);
//		sel.selectByIndex(5);
		
	List<WebElement> options = sel.getOptions();
		for(WebElement web : options) {
			sel.selectByIndex(i);
			Thread.sleep(1500);
			i++;
		}
		
	//	List<WebElement> options = sel.getAllSelectedOptions();
//		for(WebElement web : options) {
//			
//			System.out.println(web.getText());
//		
//		}
		WebElement webEle1 = sel.getFirstSelectedOption();
		WebElement webEle2 = sel.getWrappedElement();
		System.out.println(webEle1.getText());
		System.out.println(webEle1.getText());
		Thread.sleep(2000);
		driver.close();
	}

}
