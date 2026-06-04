package DemoQspider1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Draganddrop {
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
 driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
 Thread.sleep(2000);
 WebElement src1=driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
 WebElement src2=driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
 WebElement src3=driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
 WebElement src4=driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
 WebElement target1=driver.findElement(By.xpath("//div[contains(@class,'drop-column')]"));
WebElement target2=driver.findElement(By.xpath("//div[@class='drop-column min-h-[200px] bg-slate-100']"));

 
 act.dragAndDrop(src1, target1).perform();
 Thread.sleep(1000);
 act.dragAndDrop(src2, target1).perform();
 Thread.sleep(1000);
 act.dragAndDrop(src3, target2).perform();
 Thread.sleep(1500);

 act.dragAndDrop(src4, target2).perform();
 Thread.sleep(1500);
 driver.close();
 
 

 

 
 
 
	
 
 
 
	

}
}
