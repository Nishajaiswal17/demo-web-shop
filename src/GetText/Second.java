
package GetText;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Second {
	 public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("https://demowebshop.tricentis.com/");
	        Thread.sleep(3000);
	        //Forward > greater than Symbol use tag>tag>tag//
	        WebElement poll=driver.findElement(By.cssSelector(".block.block-poll>div>strong"));
	        System.out.println(poll.getText());
	        Thread.sleep(3000);
	        driver.close();
	        

}
}
