package DemoQspider1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class rating {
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
 WebElement op3=driver.findElement(By.xpath("//section[text()='Mouse Hover']"));
 act.click(op3).perform();
 Thread.sleep(2000);
 driver.findElement(By.xpath("//a[text()='Ratings']")).click();
 Thread.sleep(2000);
 WebElement op4=driver.findElement(By.xpath("//div[contains(@class,'cursor-pointer')]"));
 act.moveToElement(op4).perform();

 
}
}
