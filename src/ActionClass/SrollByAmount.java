package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SrollByAmount {
	public static void main(String[]args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(2000);
    Actions act=new Actions(driver);
    //scrolling based on x and y axis//

  WebElement facbook=  driver.findElement(By.xpath("//a[text()='Facebook']"));
  WebElement facbook1=  driver.findElement(By.xpath("//a[text()='Facebook']"));
  facbook1.click();

}
}
