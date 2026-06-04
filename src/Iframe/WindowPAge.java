package Iframe;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowPAge {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Window Alert Frame']")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("(//button[text()='Buy Now'])[1]")).click();
	
		driver.findElement(By.xpath("(//button[text()='Pay Now'])[1]")).click();
		Thread.sleep(1000);
		Alert alt=driver.switchTo().alert();
		System.out.println(alt.getText());
		Thread.sleep(1000);
		alt.accept();
		Thread.sleep(1000);
		
		driver.switchTo().parentFrame();
		
		Thread.sleep(1000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("(//button[text()='Buy Now'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button")).click();
		Thread.sleep(2000);
		Alert alt2=driver.switchTo().alert();
		System.out.println(alt2.getText());
		Thread.sleep(1000);
		alt2.accept();
		Thread.sleep(2000);
driver.switchTo().parentFrame();
		
		Thread.sleep(1000);
		driver.switchTo().frame(0);
		
		driver.quit();
		
		
		
		
		

}
}
