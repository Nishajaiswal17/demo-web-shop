package SELECTCLASSMETHOD;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectByindex {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
		 WebElement web=driver.findElement(By.id("standard_cars"));
		 Select sel=new Select(web);
		 sel.selectByIndex(3);
		 List<WebElement>option=sel.getOptions();
		 for(WebElement ww:option) {
			 if(ww.isSelected()) {
			 System.out.println(ww.getText());
		 }
			 else {
				 System.out.println(ww.isEnabled());
			 }
		 }
	}
		 
		 
		 
	
	}


