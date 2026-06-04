package DemoQspider1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Rattd {
	 public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoapps.qspiders.com/ui/mouseHover/rating?sublist=2");
	        Thread.sleep(3000);
	        
	        Actions act = new Actions(driver);
	        List<WebElement> allStars = driver.findElements(By.xpath("//*[name()='svg']"));
	        
	       
	           for(int i = 0; i < 5; i++) {
	            act.moveToElement(allStars.get(i)).click().perform();
	            Thread.sleep(1000);
	            
	        }
	        
	       
	   
	        driver.close();
	    
	        
	 }
}

	  