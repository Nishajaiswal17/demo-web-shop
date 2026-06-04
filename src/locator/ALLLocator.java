package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ALLLocator {
	public static void main(String[]args) {
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(""
				+ "");
	
			//driver.findElement(By.className(" search-box-text ")).sendKeys.("mobile");
			//	driver.findElement(By.name("q")).sendKeys("hello");
				driver.findElement(By.name("pollanswers-1")).click();
	}

}
