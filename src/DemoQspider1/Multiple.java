package DemoQspider1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Multiple {
	public static void main(String[] args) throws InterruptedException {

	    ChromeDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	 driver.get("https://demoapps.qspiders.com/");
	Thread.sleep(2000);
 WebElement op=	driver.findElement(By.xpath("//main[@data-aos='zoom-in']"));
 Actions act=new Actions(driver);
 act.click(op).perform();
 Thread.sleep(2000);
WebElement op2=driver.findElement(By.xpath("//section[text()='Mouse Actions']"));
 act.click(op2).perform();
 Thread.sleep(2000);
 driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
 Thread.sleep(2000);
 WebElement op3=driver.findElement(By.xpath("//a[text()='Drag Multiple']"));
 op3.click();
 Thread.sleep(2000);

WebElement src1=driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
 WebElement src2=driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
 WebElement t1=driver.findElement(By.id("dropZone1"));
 Thread.sleep(1000);
  WebElement src3=driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
 

 WebElement src4=driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
 WebElement t2=driver.findElement(By.id("dropZone2"));
 act.clickAndHold(src1).release(t1).perform();
 Thread.sleep(2000);
 act.clickAndHold(src2).release(t1).perform();
 Thread.sleep(2000);
 act.clickAndHold(src3).release(t2).perform();
 Thread.sleep(3000);
 act.clickAndHold(src4).release(t2).perform();
	

  
  
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 

 

}
}
