package food;

import org.openqa.selenium.chrome.ChromeDriver;

public class zomato {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		driver.close();
		Thread.sleep(5000);
	}


}
