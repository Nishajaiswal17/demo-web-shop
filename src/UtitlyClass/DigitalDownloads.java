
package UtitlyClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DigitalDownloads  extends Base{
	public static void main(String[]args) throws InterruptedException {
	
		
		precondtiton();
		login();
		
              // Click Digital Downloads
		        driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		        Thread.sleep(1000);

		        
		        WebElement albumNew = driver.findElement(By.xpath("//div[.//a[text()='3rd Album']]//span[contains(@class,'price')]"));
		        System.out.println("3rd Album Price: " + albumNew.getText());

		        WebElement musicNew = driver.findElement(By.xpath("(//div[.//a[text()='Music 2']]//span[contains(@class,'price')])[1]"));
		        System.out.println("Music 2 Price: " + musicNew.getText());

		        WebElement music2New = driver.findElement(By.xpath("(//div[.//a[text()='Music 2']]//span[contains(@class,'price')])[2]"));
		        System.out.println("Music 2 Second Price: " + music2New.getText());

		        logout();
		        postcondtion();
		        
		        
	}
		
		
	}

	
	
	


