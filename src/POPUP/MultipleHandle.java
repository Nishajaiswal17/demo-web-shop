package POPUP;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleHandle {
	public static void main(String[]args)throws InterruptedException  {
	ChromeDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(5000);
    String parentpage=driver.getWindowHandle();
    System.out.println(parentpage);
    List<WebElement>links=driver.findElements(By.xpath("//a[@target='_blank']"));
    for(WebElement web:links) {
    	web.click();
    	Thread.sleep(2000);
    }
    Thread.sleep(1000);
    Set<String>childs=driver.getWindowHandles();
    System.out.println(childs);
    
    for(String str:childs) {
    	driver.switchTo().window(str);
    	String actual_url=driver.getCurrentUrl();
    	Object youtube_url = null;
		if(actual_url.equals(youtube_url)) {
    		Thread.sleep(1000);
    		 driver.findElement(By.name("search_query")).sendKeys("mrbeast");
    	}
    	Thread.sleep(2000);
    }
 
}

    
    

}

