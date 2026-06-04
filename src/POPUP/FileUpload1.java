package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload1 {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		Thread.sleep(2000);
		
		
 WebElement uploadelement=driver.findElement(By.xpath("//input[@type='file']"));
 uploadelement.sendKeys("C:\\Users\\admin\\C:\\Users\\admin\\Downloads");
     WebElement upload=driver.findElement(By.xpath("//button[text()='Upload Resume']"));
     
    
     
 
 
		

}
}
