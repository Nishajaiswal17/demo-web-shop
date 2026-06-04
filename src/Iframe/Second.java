package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Second {
	//Nested iframe
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
		Thread.sleep(2000);
	   driver.switchTo().frame(1);
	
		//driver.switchTo().frame("iframe");
		Thread.sleep(2000);
    	driver.switchTo().frame(0);
	//	driver.findElement(By.xpath(""));
	//	driver.switchTo().frame("(//iframe)[1]");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("nisha");
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Home']")).click();

	
	}
	
	
	 
}
		
	


