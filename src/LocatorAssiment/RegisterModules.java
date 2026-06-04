package LocatorAssiment;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RegisterModules {
	public static void main(String[]args)  throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		 driver.findElement(By.className("ico-register")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("gender-male")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("FirstName")).sendKeys("nisha");
		 Thread.sleep(3000);
		 driver.findElement(By.id("LastName")).sendKeys("jaiswal");
		 Thread.sleep(3000);
		 driver.findElement(By.id("Email")).sendKeys("jaiswalnisha283@gmail.com");
		 Thread.sleep(3000);
		 driver.findElement(By.id("Password")).sendKeys("nisha@9200318603");
		 Thread.sleep(3000);
		 driver.findElement(By.id("ConfirmPassword")).sendKeys("nisha@9200318603");
		 Thread.sleep(3000);
		 driver.findElement(By.id("register-button")).click();
		 Thread.sleep(3000);
	  

		
		 driver.close();
		 
		
		
	}

}
