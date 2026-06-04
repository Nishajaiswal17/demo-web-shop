package VerfityThePAge;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;


public class VerfityPAge {
	public static void main(String[]args)throws Exception  {
		String expected_url="https://demowebshop.tricentis.com/";
	     WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     Thread.sleep(2000);
	     
	     
	     String actual_url=driver.getCurrentUrl();
	     if(expected_url.equals(actual_url)) {
	    	 System.out.println(" i am in dws homepage");
	    	 
	     }
	     else {
	    	 driver.close();
	    	 throw new Exception("i am not dws homepage");
	     }
	     driver.close();
	}
}
	     
	 



