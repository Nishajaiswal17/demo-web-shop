package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	
		public static void main(String[] args) throws InterruptedException {

	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.automationtesting.in/Static.html");

	        Actions act = new Actions(driver);

	        WebElement source1 = driver.findElement(By.id("node"));
	        WebElement source2 = driver.findElement(By.id("angular"));
	        WebElement source3 = driver.findElement(By.id("mongo"));

	        WebElement target = driver.findElement(By.id("droparea"));

	        // Drag and Drop
	        act.dragAndDrop(source1, target).perform();
	        act.dragAndDrop(source2, target).perform();
	        act.dragAndDrop(source3, target).perform();

	    }
	}
	
		
		