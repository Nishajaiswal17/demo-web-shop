package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class First {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(2000);
		//int arugment
	//	driver.switchTo().frame(0);
		//String aruments
		//driver.switchTo().frame("singleframe");
		//WEbElemnt argument
	 WebElement iframe=	driver.findElement(By.id("singleframe"));
	 driver.switchTo().frame(iframe);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("nisha");
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//a[text()='Home']")).click();

}
}
