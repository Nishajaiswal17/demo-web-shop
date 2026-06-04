package Wbelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import org.openqa.selenium.chrome.ChromeDriver;

public class commonattributes {
	public static void main(String[]args)throws InterruptedException  {

		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    Thread.sleep(5000);
	//   List<WebElement>poll= driver.findElements(By.name("pollanswers-1"));//
	    List<WebElement>poll=driver.findElements(By.xpath("//ul[@class='poll-options']/li/input "));
	    
	     
	   for(WebElement web:poll) {
		   web.click();
	   }
	   
	    
	    	

}
}
