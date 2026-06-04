package food;
import org.openqa.selenium.chrome.ChromeDriver;


public class Swiggy {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.swiggy.com/");
		driver.close();
		Thread.sleep(5000);
	}
	}

	

