package Assignment2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class gift {
	    public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("https://demowebshop.tricentis.com/");
	        Thread.sleep(5000);
	        
	        driver.findElement(By.className("ico-login")).click();
	        Thread.sleep(1000);
	        
	        driver.findElement(By.cssSelector(".email")).sendKeys("jaiswalnisha283@gmail.com");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("#Password")).sendKeys("nisha@9200318603");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("#RememberMe")).click();
	        Thread.sleep(1000);
	        
	        WebElement loginButton = driver.findElement(By.className("login-button"));
	        loginButton.click();
	        Thread.sleep(1000);
	        
	        driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.cssSelector("#giftcard_2_RecipientName")).sendKeys("nisha");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("#giftcard_2_RecipientEmail")).sendKeys("jaiswalnisha283@gmail.com");
	        Thread.sleep(1000);
	        
	        driver.findElement(By.cssSelector("#addtocart_2_EnteredQuantity")).clear();
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("#addtocart_2_EnteredQuantity")).sendKeys("2");
	        Thread.sleep(1000);
	        
	        driver.findElement(By.cssSelector(".button-1.add-to-cart-button")).click();
	        Thread.sleep(2000);
	        
	        driver.findElement(By.partialLinkText("Shopping")).click();
	        Thread.sleep(3000);
	        
	        driver.findElement(By.cssSelector(".remove-from-cart")).click();
	        Thread.sleep(2000);
	        
	        driver.findElement(By.cssSelector(".button-2.update-cart-button")).click();
	        Thread.sleep(2000);
	        
	        driver.findElement(By.cssSelector("ico-logout")).click();
	        Thread.sleep(2000);
	        
	        driver.close();
	    }
	}


