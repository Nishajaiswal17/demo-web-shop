package UtitlyClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {
	
	public static WebDriver driver=null;

	public static void precondtiton() {
     String browser="chrome";
	if(browser.equalsIgnoreCase("chrome")) {
		 driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		 driver=new FirefoxDriver();
	}
	else if(browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	else {
	driver=new ChromeDriver();
	}
	
	         driver.manage().window().maximize();
		    driver.get("https://demowebshop.tricentis.com/");
	}
	public static void login() {
		 driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys("jaiswalnisha283@gmail.com");
         driver.findElement(By.id("Password")).sendKeys("nisha@9200318603");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.className("login-button")).click();
		
	}
	public static void logout() {
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
		
	}
	public static void postcondtion() {
		driver.close();
	}
		
	
		
	

}


