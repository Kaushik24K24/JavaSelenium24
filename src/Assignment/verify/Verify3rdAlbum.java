package Assignment.verify;



import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify3rdAlbum {

	public static void main(String[] args) throws InterruptedException {


		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	    Thread.sleep(1000);
	    driver.findElement(By.partialLinkText("Digital downloads")).click();
	    Thread.sleep(1000);
	    for(int i =1;i<=3;i++) {
	    	Thread.sleep(1000);
	    	driver.findElement(By.xpath("(//input[@value='Add to cart'])["+i+"]")).click();
	    }
        Thread.sleep(1000);
     	
     	driver.findElement(By.linkText("shopping cart")).click();
     	Thread.sleep(1000);
     	driver.findElement(By.xpath("//a[text()='3rd Album']/../preceding-sibling::td[2]/input")).click();
     	Thread.sleep(1000);
     	driver.findElement(By.xpath("//input[@value='Update shopping cart']")).click();
     	Thread.sleep(2000);
     	try {
     		driver.findElement(By.xpath("//a[text()='3rd Album']"));
     	}catch(Exception e) {
     		System.out.println("3rd album removed Succesfully");
     		driver.close();
     		System.exit(0);
     	}finally {
     		System.out.println("3rd album not removed");
     	driver.close();
     	}
     	
     	
	}

}
