package Assignment2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopingCard {
	public static void main(String[]args) throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
		
		driver.findElement(By.className("recipient-name")).sendKeys("nishaj");
		
		driver.findElement(By.className("recipient-email")).sendKeys("jaiswalnisha283@gmail.com");

		driver.findElement(By.className("sender-name")).sendKeys("nisha");
	
		driver.findElement(By.className("message")).sendKeys("thank you");

		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		
		driver.findElement(By.id("add-to-cart-button-2")).click();
		driver.close();
		
	
}
	}
