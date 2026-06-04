package Wait;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayoWEb {
	public static void main(String[]args) {
	ChromeDriver driver=new ChromeDriver();
 	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://omayo.blogspot.com/");
	driver.findElement(By.xpath("//button[text()='Dropdown']")).click();
	driver.findElement(By.xpath("//a[text()='Flipkart']")).click();
	
	//child window ko handle karne ke liye
	 String parent =driver.getWindowHandle();
	 Set<String>child=driver.getWindowHandles();
	 for(String web:child) {
		 if(!web.equals(parent)) {
			 driver.switchTo().window(web);
		 }
	 }
	 try {
			driver.findElement(By.xpath("//span[text()='✕']")).click();
		} catch (Exception e) {
			System.out.println("Popup not displayed");
		}
	driver.findElement(By.xpath("//input[@name='q']")).sendKeys("mobile");
	driver.navigate().back();
   
	
	
	 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));

	wait1.until(ExpectedConditions.elementToBeClickable(By.id("timerButton"))).click();
	
	Alert alt=driver.switchTo().alert();
	System.out.println(alt.getText());
	
	alt.accept();
	driver.quit();
	}
	        
	
	
	
	
	
	
	
	
	

}  
	

