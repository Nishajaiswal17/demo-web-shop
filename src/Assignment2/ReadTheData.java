package Assignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ReadTheData {
	public static void main(String[]args)throws Exception  {
		
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("file:///C:/Users/admin/Downloads/demo%20(2).html");
    Thread.sleep(2000);
    WebElement singleselect=driver.findElement(By.id("standard_cars"));
    Select sel=new Select(singleselect);
    List<WebElement>options=sel.getOptions();
    int i=0;
    for(WebElement web:options) {
    	System.out.println(web.getText());
    }
    driver.close();
	}
	
}

   