package JAvaScriptExctuer;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;


public class ExcuteScript {
	public static void main(String[]args) throws InterruptedException{
		//open the browser
		WebDriver driver= new ChromeDriver();
		//miximize the browser
		driver.manage().window().maximize();
		//get the webpage
		driver.get("http://omayo.blogspot.com/");
		Thread.sleep(2000);
		JavascriptExecutor js=(JavascriptExecutor ) driver;
		js.executeScript("window.scrollBy(0,1000);");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1000);");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,1000);");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,-1000);");
		
		
		
	
}
	
	
	
	

}
