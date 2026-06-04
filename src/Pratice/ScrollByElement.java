package Pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByElement {
	public static void main(String[]args)  {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	 driver.get("https://demowebshop.tricentis.com/");
	 Actions act = new Actions(driver);
		WebElement option = driver.findElement(By.xpath("//a[contains(text(),'YouTube')]"));
		act.scrollToElement(option).click().perform();
	
	
	

}
}
