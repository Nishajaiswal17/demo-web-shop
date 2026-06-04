
package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		
		
		
		driver.findElement(By.id("email")).sendKeys("jaiswalnisha233@mail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("nisha@123");
		Thread.sleep(2000);
		driver.findElement(By.id("confirm-password")).sendKeys("nisha@123");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		
		

}

}