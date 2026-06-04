package SELECTCLASSMETHOD;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectOption {

		public static void main(String[]args) throws InterruptedException {
			ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
		 WebElement MultiSelect=driver.findElement(By.id("multiple_cars"));
		 Select sel=new Select(MultiSelect);
		 sel.selectByIndex(2);
		 Thread.sleep(1000);
		 sel.selectByIndex(3);
		 Thread.sleep(1000);
		 sel.selectByIndex(4);
		 Thread.sleep(1000);
		 sel.selectByIndex(5);
		 Thread.sleep(1000);
		 sel.selectByIndex(1000);
		 List<WebElement> all= sel.getAllSelectedOptions();
		 for(WebElement allsel:all) {
			 System.out.println(allsel.getText());
		 }
		 driver.close();
		
		 

}
	}
