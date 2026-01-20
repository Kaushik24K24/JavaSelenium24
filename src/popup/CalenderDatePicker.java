package popup;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderDatePicker {

	public static void main(String[] args) throws InterruptedException {
		LocalDate date = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		//Today date
		String todayDate = date.format(formatter);
		System.out.println(todayDate);
		
		//Date after 120 days
		LocalDate plus = date.plusDays(120);
		String plusDays = plus.format(formatter);
		System.out.println(plusDays);
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
//		driver.get("https://demo.automationtesting.in/Datepicker.html");
//		Thread.sleep(1500);
//		driver.findElement(By.id("datepicker2")).sendKeys("09/24/2001");
		
		driver.get("https://www.easemytrip.com/flights.html");
		Thread.sleep(1500);
		driver.findElement(By.id("ddate")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[contains(@id,'"+todayDate+"')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(1000);
         for(;true;) {
		List<WebElement> plusdatess = driver.findElements(By.xpath("//li[contains(@id,'"+plusDays+"')]"));
		if(plusdatess.isEmpty()) {
			driver.findElement(By.id("img2Nex")).click();
		}else {
			plusdatess.get(0).click();
			break;
			}
         }
		

	}

}
