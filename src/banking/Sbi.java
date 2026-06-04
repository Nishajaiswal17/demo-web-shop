package banking;

import org.openqa.selenium.chrome.ChromeDriver;

public class Sbi {
	public static void main(String[]args) throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://onlinesbi.sbi.bank.in/");
		driver.close();
		Thread.sleep(5000);
	}

}
