package SELECTCLASSMETHOD;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetWrappedElement {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
	 WebElement MultiSelect=driver.findElement(By.id("multiple_cars"));
	 Select sel=new Select(MultiSelect);
	 
	WebElement wrapement= sel.getWrappedElement();
	System.out.println(wrapement.getTagName());
	System.out.println(wrapement.getText());
	driver.close();
	

	
	
	

}
}
