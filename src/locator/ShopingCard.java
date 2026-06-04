package locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ShopingCard {
	public static void main(String[]args) throws InterruptedException {
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//get the web page
		driver.get("https://demowebshop.tricentis.com/");
		WebElement shopping =driver.findElement(By.className("cart-label"));
		shopping.click();
		Thread.sleep(2000);
		driver.close();
	}

}
