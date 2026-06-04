package SingleSelectDropdownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assiment {
public static void main(String[]args)throws Exception  {
		
	    WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
	    Thread.sleep(2000);
	    
	    WebElement multiselect=driver.findElement(By.id("multiple_cars"));
	    Select sel=new Select(multiselect);
	    
	    
	    
	    
	  

}
}
