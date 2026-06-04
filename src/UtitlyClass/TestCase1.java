package UtitlyClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TestCase1 extends Base {
	public static void main(String[]args)  throws InterruptedException{
		precondtiton();
		login();
		Thread.sleep(3000);
		driver.findElement(By.name("q")).sendKeys("mouse");
		Thread.sleep(3000);
	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	    Thread.sleep(3000);
	    logout();
	    postcondtion();
		  

}
}
