package MultipageWebsite;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class openPAge {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	     driver.get("file:///C:/Users/admin/Downloads/MultipleWindow%20(1).html");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[contains(@value,'Open Food Sites')]")).click();
		 Thread.sleep(35000);
		 String parent=driver.getWindowHandle();
		   Set<String>childs=driver.getWindowHandles();
		
		    for (String w : childs) {
		          if (!w.equals(parent)) {
		             driver.switchTo().window(w); 
		            driver.close();   
		        }
		    }
	}
		    
		   
	
		
		
		
		
	
}

