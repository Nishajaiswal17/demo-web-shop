
package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleNested1 {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Default']")).click();
		driver.switchTo().frame(0);
		driver.findElement(By.id("username")).sendKeys("nisha");
		
		driver.findElement(By.id("password")).sendKeys("nisha@123");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		

}
}
