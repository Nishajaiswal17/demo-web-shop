package RealtivePath;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import org.openqa.selenium.chrome.ChromeDriver;

public class Shopping {
	public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
     Thread.sleep(2000);
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.navigate().to("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//span[@class='cart-label']")).click();

}
}

