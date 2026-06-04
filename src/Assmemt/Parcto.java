package Assmemt;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parcto {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.practo.com/");
		driver.close();
	}
	}


