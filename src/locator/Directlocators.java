package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Directlocators  {
	public static void main(String[]args) throws  InterruptedException {
		//open the browser
		
		
		
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//enter the dws page
		driver.get("https://demowebshop.tricentis.com/");
		WebElement searchField=driver.findElement(By.tagName("input"));
		searchField.sendKeys("iphone");
		Thread.sleep(3000);
		driver.close();
		
	}

}
