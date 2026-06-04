package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FIleUpload {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\admin\\Downloads\\AutoMation++ManualTesting (6).pdf");
		driver.close();
		

		
	}

}
