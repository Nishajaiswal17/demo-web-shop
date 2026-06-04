package UtitlyClass;

import org.openqa.selenium.By;

public class testcase2 extends Base {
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

	