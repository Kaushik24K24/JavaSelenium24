package UitlityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class VerifyMobile extends BaseClass {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String excepted = "Mobile";
		preCondition();
		login();
		WebElement searchfile = driver.findElement(By.id("small-searchterms"));
		searchfile.sendKeys(excepted);
		String actual = searchfile.getAttribute("value");
		if(excepted.equals(actual)) {
			System.out.println("Data is Matched Successfully");
		}else {
			System.out.println("Not Matched");
			logout();
			preCondition2();
		}
		logout();
		preCondition2();
		
		

	}

}
