package SingleSelectDropdownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.neilalexander.jnacl.crypto.salsa20;

public class SelectAll {
public static void main(String[]args)throws Exception  {
		
	    WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
	    Thread.sleep(2000);
	    
	    WebElement multiselect=driver.findElement(By.id("multiple_cars"));
	    Select sel=new Select(multiselect);
	   
	    Thread.sleep(2000);
	    
	 //   List<WebElement>options=driver.findElements(By.xpath("\ssss"))//
	    List<WebElement>options=sel.getOptions();
	    int i=0;
	    for(WebElement web:options) {
	    	sel.selectByIndex(i++);
	    	Thread.sleep(2000);
	    
	    }

}
}
