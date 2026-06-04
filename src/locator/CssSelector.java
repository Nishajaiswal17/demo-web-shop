package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
//tagname[an="an];

public class CssSelector {
	public static void main(String[]args) throws InterruptedException {

	
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(4000);
//	/driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
//	driver.findElement(By.cssSelector("input[value='Search']")).click();  or//
//	driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("laptop");
//	Thread.sleep(4000);//
//	driver.findElement(By.cssSelector(".button-1.search-box-button")).click();//
//	Thread.sleep(4000);//
	driver.findElement(By.cssSelector("input[type='text']")).sendKeys("lipstick");
	Thread.sleep(4000);
	driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
	Thread.sleep(4000);
	
	driver.close();
	}
}
