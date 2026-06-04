package locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Wishlist {
	public static void main(String[]args) throws InterruptedException{
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		//miximize the browser
		driver.manage().window().maximize();
		//get the webpage
		driver.get("https://demowebshop.tricentis.com/");
		//login page 
		WebElement Wishlist= driver.findElement(By.className("ico-wishlist"));
		Wishlist.click();
		Thread.sleep(5000);
		driver.close();
		
	
	}

}
	


