package Assignment2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DWSpage {
	public static void main(String[]args)throws Exception  {
		String expected_url="https://demowebshop.tricentis.com/";
		String expected_title="Demo Web Shop. Login";
	     WebDriver driver=new ChromeDriver();
	     Thread.sleep(2000);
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
	     Thread.sleep(2000);
	     driver.findElement(By.className("ico-login")).click();
	     Thread.sleep(2000);
	     String actual_title=driver.getTitle();
	     if(expected_title.equals(actual_title)) {
	       	 System.out.println(" i am login page");
	        }
	        else {
	       	 driver.close();
	       	 throw new Exception("i am not login page");
	        }
	     driver.close();
	    
	     
	     
	     
	     

}
}


