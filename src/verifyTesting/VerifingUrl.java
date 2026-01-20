package verifyTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifingUrl {

	public static void main(String[] args) throws InterruptedException {
		String expected_url = "https://demowebshop.tricentis.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
     	Thread.sleep(1000);
     	String actual_url = driver.getCurrentUrl();
     	if(expected_url.equals(actual_url))
     		System.out.print("entered into correct url");
     	else
     		System.out.print("enteered into wrong url");
        
	}

}
