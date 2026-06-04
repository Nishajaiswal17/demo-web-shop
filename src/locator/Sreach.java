package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class Sreach {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");

		//find the element//
		WebElement sreachfield=driver.findElement(By.tagName("input"));
		//perfrom action the element//
		sreachfield.sendKeys("laptop");
		driver.close();
	}

}
