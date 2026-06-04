package POPUP;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderWithoutTextField {
	public static void main(String[] args) throws InterruptedException {
		
		//logic for today and afterdate 
		LocalDate date=LocalDate.now();
		LocalDate afterdate=date.plusDays(120);
		
		//create formate
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("/dd/MM/yyyy");
		String todaydate=date.format(formatter);
		String plusdate=afterdate.format(formatter);
		
		//script
		 ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-notifications");  //notification pop 
	        
	        ChromeDriver driver = new ChromeDriver(options);
	        driver.manage().window().maximize();
	        driver.get("https://www.easemytrip.com/");
	        Thread.sleep(2000);
	        driver.findElement(By.id("dvfarecal")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//li[@id='"+todaydate+"']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.id("divRtnCal")).click();
	        for(;;) {
	        	List<WebElement>returndate=(List<WebElement>) driver.findElement(By.xpath("//li[@id='\"+plusdate+\"']"));
	        	
				if(returndate.isEmpty()) {
	        		driver.findElement(By.id("img2Nex")).click();
	        	}
	        	else {
	        		returndate.get(0).click();
	        		break;
	        	}
	        	Thread.sleep(2000);
	        }
	        Thread.sleep(2000);
	        driver.close();
	        
	        
	
		
		
	
		

}
}
