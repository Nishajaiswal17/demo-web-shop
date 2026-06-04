package JAvaScriptExctuer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisableSendkeys {
	 public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	           driver.get("https://demo.automationtesting.in/Datepicker.html");
	        Thread.sleep(3000);
	        JavascriptExecutor js=(JavascriptExecutor)driver;
	        WebElement DisableTextField=driver.findElement(By.id("datepicker1"));
	      //  js.executeScript("arugments[0].value='04/05/2026'",DisableTextField );
	        js.executeScript("arguments[0].value='04/05/2026'", DisableTextField);
	        
	        

}
}
