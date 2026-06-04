package JAvaScriptExctuer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollByView {
	public static void main(String[]args) throws InterruptedException{
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		//miximize the browser
		driver.manage().window().maximize();
		//get the webpage
		driver.get("http://omayo.blogspot.com/");
		Thread.sleep(2000);
		WebElement drop=driver.findElement(By.className("dropbtn"));
		driver.executeScript("arguments[0].scrollIntoView(true);", drop);
		

}

}