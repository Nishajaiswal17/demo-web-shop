package locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class login {
	public static void main(String[]args) throws InterruptedException{
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		//miximize the browser
		driver.manage().window().maximize();
		//get the webpage
		driver.get("https://demowebshop.tricentis.com/");
		//login page 
	    driver.findElement(By.className("ico-login")).click();
	
		Thread.sleep(3000);
		driver.close();
		
	
	}

}
