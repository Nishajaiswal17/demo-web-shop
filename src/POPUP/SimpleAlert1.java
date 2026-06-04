package POPUP;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleAlert1 {
	public static void main(String[]args) throws InterruptedException{
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		//miximize the browser
		driver.manage().window().maximize();
		//get the webpage
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector(" .button-1.search-box-button")).click();
		Alert alt=driver.switchTo().alert();
		System.out.println(alt.getText());
		Thread.sleep(1000);
		alt.accept();
		driver.quit();


}
}
