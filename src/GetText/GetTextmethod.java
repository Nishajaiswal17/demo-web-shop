package GetText;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextmethod {
	 public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("https://demowebshop.tricentis.com/");
	        Thread.sleep(3000);
	   WebElement register=  driver.findElement(By.className("ico-register"));
	   Thread.sleep(5000);
	   String reg=register.getText();
	   System.out.println(reg);
	   Thread.sleep(5000);
	  driver.close();
	   
	   
	        
}
}
