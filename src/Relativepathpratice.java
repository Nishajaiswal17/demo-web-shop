import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class Relativepathpratice {
	public static  void main(String[]args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//driver.findElement(By.linkText("Books")).click();//
		//driver.findElement(By.xpath("(//strong[text()='Newsletter']")).click();//
	//	driver.findElement(By.xpath("//strong[text()='Community poll']")).click();//
	//	driver.findElement(By.xpath("//a[@class='ico-register']")).click();//
		//driver.findElement(By.xpath("//a[contains(@class,'ico-login')]")).click();//
		//driver.findElement(By.xpath("//a[contains(@class,'ico-wishlist')]")).click();//
		//driver.findElement(By.xpath("(//a[contains(@class,'ico-login')])[1]")).click();//
		//driver.findElement(By.xpath("//h1[contains(text(),'Welcome, Please Sign In!')]")).click();//
	//
		//driver.findElement(By.xpath("//(strong[text()='Newsletter'])[1]")).click();//
		driver.findElement(By.xpath("(//(strong[text()='Newsletter'])[1]")).click();
		
		
		
		Thread.sleep(3000);
		driver.close();
		
		
	}

	
}


