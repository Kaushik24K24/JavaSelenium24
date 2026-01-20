package verifyTesting;

import java.net.SocketException;

import org.openqa.selenium.chrome.ChromeDriver;

//@SuppressWarnings(value = { "" })
public class VerfiyTitle {

	public static void main(String[] args) throws Exception {

		String expected_title="Demo Web Shop";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
   		driver.get("https://demowebshop.tricentis.com/");
   		Thread.sleep(1000);
   		String atual_Title=driver.getTitle();
   		if(expected_title.equals(atual_Title)) {
   			System.out.print("Correct Title");
   		}
   		else {
   			System.out.print("Wrong title");
   			driver.close();
   			throw new Exception("I am out");
   		}
   		driver.close();
	}

}
