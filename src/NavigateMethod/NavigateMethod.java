package NavigateMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethod {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(50000);
		driver.manage().window().maximize();
		Thread.sleep(50000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(50000);
		// enter into another page//
		driver.navigate().to("https://www.amazon.in/");
		Thread.sleep(50000);
		//back to demo webpage //
		driver.navigate().back();
		Thread.sleep(50000);
		//forword the page//
		driver.navigate().forward();
		Thread.sleep(50000);
		
		//refresh the page//
		driver.navigate().refresh();
		Thread.sleep(50000);
		//close the browser
		driver.close();
		
	
		
	}

}
