package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Classname {
	public static void main(String[]args) throws InterruptedException {
		//open the browser
		
		
		
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//enter the dws page
		driver.get("https://demowebshop.tricentis.com/");
		WebElement register=driver.findElement(By.className("ico-register"));
		register.click();
		Thread.sleep(5000);
		driver.close();
		
	}

}


