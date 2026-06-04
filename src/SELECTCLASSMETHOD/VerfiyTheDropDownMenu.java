package SELECTCLASSMETHOD;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerfiyTheDropDownMenu {
	public static void main(String[]argas) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
		 WebElement Multiple=driver.findElement(By.id("multiple_cars"));
		 Select sel=new Select(Multiple);
		 Thread.sleep(2000);
		 sel.selectByIndex(1);
		 if(sel.isMultiple()) {
			 Thread.sleep(2000);
			 sel.deselectByIndex(1);
			 System.out.println("its is multipleselect dropdown mewnu");
			 
		 }
		 else {
			 System.out.println("its is selectdropdown menu");
		 }
		 
		
	}

}

