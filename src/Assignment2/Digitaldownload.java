package Assignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Digitaldownload {

    public static void main(String[] args) throws Exception {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
          driver.get("https://demowebshop.tricentis.com/digital-downloads");
         Thread.sleep(2000);
         WebElement sortbydropdown = driver.findElement(By.id("products-orderby"));
         Select sel = new Select(sortbydropdown);

         List<WebElement> options = sel.getOptions();
         
         try {
 	    	driver.findElement(By.xpath("//h1[text()='Digital downloads']"));
 	    	System.out.println("i am dds page");
 	    	int i1=0;
 	        for(WebElement web:options) {
 	        	sortbydropdown  = driver.findElement(By.id("products-orderby"));
 	               sel = new Select(sortbydropdown);
 	        	sel.selectByIndex(i1++);
 	    	
 	    }
         }
 	    catch(Exception e) {
 	    	driver.close();
 	    	throw new Exception("testcase fail and i am not dds page");
 	    }

         
        

        
       
        
        driver.close();
    }
}

       
      
    
