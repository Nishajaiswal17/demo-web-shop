package bro;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
	public static void main(String[]args) throws  InterruptedException {
		//open the browser
	
	ChromeDriver driver=new ChromeDriver();
	//maximize the browser
	driver.manage().window().maximize();
	driver.get("https://crickpay.net/admin/dashboard");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@placeholder='Enter Your Email Address']")).sendKeys("satya@workeye.in");
	driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456");
	driver.findElement(By.xpath("//button[text()='Sign Me In']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//span[@class='nav-text'])[4]")).click();

	

	
	
}

}
