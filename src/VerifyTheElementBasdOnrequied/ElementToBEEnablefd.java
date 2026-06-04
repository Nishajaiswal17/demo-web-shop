package VerifyTheElementBasdOnrequied;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementToBEEnablefd {
	public static void main(String[]args) throws Exception {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement excellent=driver.findElement(By.id("pollanswers-1"));
		if(excellent.isEnabled()) {
			System.out.println("testCase is pass ans excellect button id enabled");
			excellent.click();
			
		}
		else {
			driver.close();
			throw new Exception("testcase is fail and excellent button is disabled");
		}	
		driver.close();
		
		
	

}
}
