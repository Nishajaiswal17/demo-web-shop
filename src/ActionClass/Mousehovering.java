package ActionClass;

import java.awt.event.ActionEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehovering {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		Actions action=new Actions(driver);
		WebElement men=driver.findElement(By.xpath("//a[text()='Men']"));
		action.moveToElement(men).perform();
	    
		Thread.sleep(2000);
		WebElement men2=	driver.findElement(By.xpath("//a[text()='T-Shirts']"));
		Thread.sleep(2000);
		  action.click(men2).perform();
		
		  
		
		
		  

}
}
