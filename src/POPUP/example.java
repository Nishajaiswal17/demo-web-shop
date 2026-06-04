package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class example {
	 public static void main(String[] args) throws InterruptedException {
		 ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			
	 driver.get("https://www.easemytrip.com/");

      Thread.sleep(3000);

  
     Actions act = new Actions(driver);


     WebElement menu = driver.findElement(By.xpath("//span[text()='Flights']"));
     act.moveToElement(menu).perform();

     Thread.sleep(2000);

  
     act.click(menu).perform();

     Thread.sleep(3000);

     driver.quit();

}
}
