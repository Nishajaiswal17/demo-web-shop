package Pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClick {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions act=new Actions(driver);
		WebElement action=driver.findElement(By.xpath("//span[text()='right click me']"));
		act.contextClick().perform();
		WebElement action2=driver.findElement(By.xpath("//span[text()='Copy']"));
		act.click(action2).perform();
		
		
		
		
	

}
}

