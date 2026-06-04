package Wait;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class OmyaoWeb {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
	 	driver.manage().window().maximize();
	  driver.get("https://omayo.blogspot.com/");
	  driver.findElement(By.xpath("//button[text()='Dropdown']")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//a[text()='Flipkart']")).click();
	  Thread.sleep(2000);
	  String parent =driver.getWindowHandle();
		 Set<String>child=driver.getWindowHandles();
		 for(String web:child) {
			 if(!web.equals(parent)) {
				 driver.switchTo().window(web);
			 }
		 }
		 driver.findElement(By.xpath("//input[@name='q']")).sendKeys("mobille");

}
}
