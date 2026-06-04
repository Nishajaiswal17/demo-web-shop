
package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.netty.util.AsciiString;

public class DoubleClick {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	 WebElement doublec=driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
	 act.doubleClick(doublec).perform();
	 
		
	}

}
