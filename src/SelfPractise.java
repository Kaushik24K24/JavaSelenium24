import org.openqa.selenium.chrome.ChromeDriver;

public class SelfPractise {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.confirmtkt.com/");
	}
}
