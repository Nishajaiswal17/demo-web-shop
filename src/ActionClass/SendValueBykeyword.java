package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendValueBykeyword  
{
	public static void main(String[] args) throws InterruptedException {

    ChromeDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
 driver.get("https://demowebshop.tricentis.com/");
Thread.sleep(5000);
  Actions act=new Actions(driver);
  WebElement sreachfiled=driver.findElement(By.id("small-searchterms"));
  act.sendKeys(sreachfiled,"computer").perform();
  
  Thread.sleep(2000);
  act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
  

  

}
}
