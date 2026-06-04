
package SELECTCLASSMETHOD;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectByValue {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
		Thread.sleep(3000);
		WebElement element=driver.findElement(By.id("standard_cars"));
		Select sel=new Select(element);
		sel.selectByValue("merc");
		List<WebElement>options=sel.getOptions();
		
		for(WebElement web:options) {
			if(web.isSelected())
			System.out.println(web.getText());
			
		}
		
		

}
}
