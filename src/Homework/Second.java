package Homework;

import org.openqa.selenium.chrome.ChromeDriver;

public class Second {
	public static void main(String[]args)throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("");
	     Thread.sleep(5000);
	     

}
}
