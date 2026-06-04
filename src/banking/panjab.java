package banking;

import org.openqa.selenium.chrome.ChromeDriver;

public class panjab {
	public static void main(String[]args) throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.pnbindia.in/home.html");
		driver.close();
		Thread.sleep(4000);
		
	}


}
