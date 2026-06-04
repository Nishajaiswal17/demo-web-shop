package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrame {
	public static void main(String[]args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[text()='Multiple iframe']")).click();
	Thread.sleep(2000);
	
	driver.switchTo().frame(1);
	Thread.sleep(2000);
	driver.findElement(By.id("username")).sendKeys("nisha");
	Thread.sleep(2000);
	driver.findElement(By.id("password")).sendKeys("nisha@123");
	Thread.sleep(2000);
	driver.findElement(By.id("submitButton")).click();


}
}
