package banking;

import org.openqa.selenium.chrome.ChromeDriver;

public class mahashrta {
	public static void main(String[]args) throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://bankofmaharashtra.bank.in/");
		driver.close();
		Thread.sleep(4000);
		
	}


	

}
