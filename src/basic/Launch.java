package basic;

import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.chrome.ChromeDriverInfo;

public class Launch {
      public static void main(String[] args) throws InterruptedException {
    	  ChromeDriver driver = new ChromeDriver();
    	  
    	  //maximize the browser
    	  driver.manage().window().maximize();
    	  
    	  
    	  //enter into dws
    	  driver.get("https://demowebshop.tricentis.com/");
  
    	  //close the 
    	  Thread.sleep(2000);
    	  driver.close();
    	  }
}
