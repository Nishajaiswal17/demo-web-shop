package locator;



import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
	//open the browser
	
	public static void main(String[]args) throws  InterruptedException {
		//open the browser
	
	ChromeDriver driver=new ChromeDriver();
	//maximize the browser
	driver.manage().window().maximize();
	driver.get("https://crickpay.net/admin/dashboard");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@placeholder='Enter Your Email Address']")).sendKeys("hii");
	
	
}
}
