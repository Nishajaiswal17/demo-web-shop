package UtitlyClass;

import org.openqa.selenium.By;

public class FunctionTesting extends Base {
	public static void TestCase1() throws InterruptedException {
		System.out.println("i am testcase");
		precondtiton();
		login();
	
		driver.findElement(By.name("q")).sendKeys("mouse");
	
	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	   
	    logout();
	    postcondtion();
	}
	public static void testcase2()  {
		System.out.println("i am testcase2");
		precondtiton();
		login();

		driver.findElement(By.name("q")).sendKeys("mouse");
	
	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	    
	    logout();
	    postcondtion();
		
	}
	public static void testcase3()  {
		System.out.println("i am testcase3");
		precondtiton();
		login();
		
		driver.findElement(By.name("q")).sendKeys("mouse");
		
	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	 
	    logout();
	    postcondtion();
		
	}
	public static void testcase4() {
		System.out.println("i am testcase4");
		precondtiton();
		login();
		
		driver.findElement(By.name("q")).sendKeys("mouse");
		
	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	   
	    logout();
	    postcondtion();
		
	}
	public static void testcase5() {
		System.out.println("i am testcase5");
		precondtiton();
		login();
		
		driver.findElement(By.name("q")).sendKeys("mouse");

	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	    
	    logout();
	    postcondtion();
		
	}
	
}

	


