package Assmemt;
import org.openqa.selenium.chrome.ChromeDriver;


public class Snapdeal {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.snapdeal.com/");
		driver.close();
		
	}

}
