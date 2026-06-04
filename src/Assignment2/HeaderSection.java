package Assignment2;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class HeaderSection {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-register")).click();
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.className("cart-label")).click();
		driver.findElement(By.className("ico-wishlist")).click();
		driver.close();
			
	}

}
