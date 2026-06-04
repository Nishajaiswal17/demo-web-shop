package Pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagElement {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.tagName("input")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys(args);
		Thread.sleep(2000);
		driver.findElement(By.id("small-searchterms")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[value='Search")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#small-searchterms")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("html/body/div[4]/div/div/div/div/ul/li/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("html/body/div[4]/div/div/div/div/ul/li[2]/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("html/body/div[4]/div/div/div/div/ul/li[3]/a/span")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("html/body/div[4]/div/div/div/div/ul/li[4]/a/span")).click();
	}
}
		
		

		
	
	



