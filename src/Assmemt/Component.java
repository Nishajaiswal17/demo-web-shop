package Assmemt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Component {
	public static void main(String[]args)throws InterruptedException  {

	ChromeDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(5000);

 WebElement d= driver.findElement(By.xpath("//input[@id='pollanswers-1']"));
 d.click();
 
   
    

}
}
