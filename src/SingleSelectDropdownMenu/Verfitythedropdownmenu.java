package SingleSelectDropdownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Verfitythedropdownmenu {public static void main(String[]args)throws Exception  {
	
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
    Thread.sleep(2000);
    WebElement singleselect=driver.findElement(By.id("standard_cars"));
    Select sel=new Select(singleselect);
    sel.selectByVisibleText("Audi");
    
    
    if(sel.isMultiple()) {
    	sel.deselectByVisibleText("Audi");
    	System.out.println("deselect is performed");
    }
    else {
    	System.out.println("deselect is not performed ..");
    	System.out.println("because dropdown menu is a singleselect");
    }
    Thread.sleep(2000);
    driver.close();
   
    
}
}
