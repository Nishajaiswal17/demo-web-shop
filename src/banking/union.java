package banking;
import org.openqa.selenium.chrome.ChromeDriver;

public class union {
	public static void main(String[]args) throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.unionbankonline.co.in/");
		driver.close();
		Thread.sleep(4000);
		
	}

}
