package Assmemt;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Firstdwslogin {
	public static void main(String[]args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(5000);
    Actions act = new Actions(driver);

 // total links count
 int size = driver.findElements(By.xpath("//a[@target='_blank']")).size();

 for(int i = 0; i < size; i++) {

     List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
     WebElement web = links.get(i);

     act.scrollToElement(web).perform();

     // CTRL + Click → new tab open karega bina issue ke
     act.keyDown(Keys.CONTROL).click(web).keyUp(Keys.CONTROL) .perform();

     Thread.sleep(1000);
 }

 
 
 
 

}
	}

    
    