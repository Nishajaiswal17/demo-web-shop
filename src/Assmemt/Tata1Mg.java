package Assmemt;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tata1Mg {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.1mg.com/");
		driver.close();
	}
	

}
