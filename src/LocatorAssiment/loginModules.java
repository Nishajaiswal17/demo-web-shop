package LocatorAssiment;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class loginModules {
	public static void main(String[]args)  throws InterruptedException{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
            driver.findElement(By.className("ico-login")).click();
		 Thread.sleep(5000);
		driver.findElement(By.id("Email")).sendKeys("jaiswalnisha283@gmail.com");
		 Thread.sleep(5000);
		 
		driver.findElement(By.id("Password")).sendKeys("nisha@9200318603");
		 Thread.sleep(5000);
		driver.findElement(By.id("RememberMe")).click();
		 Thread.sleep(5000);
			driver.findElement(By.className("login-button")).click();
		
		 Thread.sleep(3000);
		driver.close();
		
	
		
	}

}
