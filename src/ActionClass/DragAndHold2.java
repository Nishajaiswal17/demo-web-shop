package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndHold2 {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Static.html");
		Actions act=new Actions(driver);
		WebElement source2=driver.findElement(By.id("angular"));
		WebElement target1=driver.findElement(By.id("droparea"));
		WebElement source3=driver.findElement(By.id("mongo"));
	    WebElement source1=driver.findElement(By.id("node"));
	    act.dragAndDrop(source3, target1).perform();
		
			act.dragAndDrop(source2, target1).perform();
			act.dragAndDrop(source3, target1).perform();
		
			
			driver.close();
			
		  
	}
}

			
		
