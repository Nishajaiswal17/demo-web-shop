package SingleSelectDropdownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectdown {
public static void main(String[]args)throws Exception  {
		
	    WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
	    Thread.sleep(2000);
	    
	    WebElement multiselect=driver.findElement(By.id("multiple_cars"));
	    Select sel=new Select(multiselect);
	    Thread.sleep(2000);
	    sel.selectByVisibleText("Audi");
	    Thread.sleep(2000);
	    sel.selectByValue("bmw");
	    Thread.sleep(2000);
	    sel.deselectAll();
	   // sel.selectByIndex(3);
	  //  Thread.sleep(2000);
	  //  sel.deselectByIndex(3);
	  //  Thread.sleep(2000);
	   // sel.deselectByValue("bmw");
	   // Thread.sleep(2000);
	  //  sel.deselectByVisibleText("Audi");
	    
	   // Thread.sleep(2000);
	   // sel.deselectAll();//
	    
	    

}
}
