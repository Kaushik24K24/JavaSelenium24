package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CombineExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] url = {"https://www.flipkart.com/","https://www.amazon.in/","https://www.shoppersstack.com/","https://www.zeptonow.com/","https://www.messho.com/"};
		
		
        for(int i=0;i<5;i++) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url[i]);
		driver.close();
        }
	}

}
