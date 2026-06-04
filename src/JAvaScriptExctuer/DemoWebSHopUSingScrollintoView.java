package JAvaScriptExctuer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebSHopUSingScrollintoView {
	 public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("https://demowebshop.tricentis.com/");
	        Thread.sleep(3000);
	 WebElement Fac= driver.findElement(By.xpath("//a[text()='Facebook']"));
	   Fac.click();
		driver.executeScript("arguments[0].scrollIntoView(true);", Fac);
	//	driver.executeScript("arguments[0].scrollIntoView(true);", Fac);
	 
	        
	        

}
}
