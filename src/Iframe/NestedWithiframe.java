package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedWithiframe {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("nisha");
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(1);
		driver.findElement(By.id("password")).sendKeys("nisha@123");
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(2);
		driver.findElement(By.id("confirm")).sendKeys("nisha@123");
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(3);
		driver.findElement(By.id("submitButton")).click();
		driver.switchTo().parentFrame();
		
		driver.close();
		
		
	}
}
		
		
		



