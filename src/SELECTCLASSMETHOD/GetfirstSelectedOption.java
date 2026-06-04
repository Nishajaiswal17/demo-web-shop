package SELECTCLASSMETHOD;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetfirstSelectedOption {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
	 WebElement MultiSelect=driver.findElement(By.id("multiple_cars"));
	 Select sel=new Select(MultiSelect);
	// List<WebElement>option=sel.getOptions();
	//  int i=1;
	// for(WebElement web:option) {
    //   sel.selectByIndex(i++);
	//  WebElement firstsel=sel.getFirstSelectedOption();
	// System.out.println(firstsel.getText());
	    sel.selectByIndex(1);
	    sel.selectByIndex(2);
	    sel.selectByIndex(3);
	    sel.selectByIndex(4);
	    
		WebElement firstSel=sel.getFirstSelectedOption();
		System.out.println(firstSel.getText());
		 driver.close();
	
		 
	 

}

	}



