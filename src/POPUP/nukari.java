package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class nukari {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		driver.findElement(By.id("register_Layer")).click();
		driver.findElement(By.id("name")).sendKeys("nishajaiswal");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("nishajaiswal.cse20@ggct.co.in");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("nisha@123");
		Thread.sleep(2000);
		driver.findElement(By.id("mobile")).sendKeys("1223444331");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[@class='main-3']")).click();
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\admin\\Downloads\\AutoMation++ManualTesting (6).pdf");
         driver.findElement(By.xpath("//button[text()='Register now']")).click();
		
       
		
		
		
		
		
         
         


}
}
