package SingleSelectDropdownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class singleDropDown {
	public static void main(String[]args)throws Exception  {
		
	    WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
	    Thread.sleep(2000);
	    WebElement singleselect=driver.findElement(By.id("standard_cars"));
	    Select sel=new Select(singleselect);
	    
	    sel.selectByValue("hda");
	    Thread.sleep(2000);
	    sel.selectByIndex(8);
	    Thread.sleep(2000);
	    sel.selectByVisibleText("Audi");
	    Thread.sleep(2000);
	    
	    sel.deselectByValue("bmw");
	    Thread.sleep(2000);
	    sel.deselectByIndex(3);
	    Thread.sleep(2000);
	    sel.deselectByVisibleText("Audi");
	    Thread.sleep(2000);
	    driver.close();
	    
	 
	    

	    
}
}
