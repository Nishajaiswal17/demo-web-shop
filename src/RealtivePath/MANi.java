package RealtivePath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MANi {
	public static void main(String[]args)throws InterruptedException { {
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//enter into dws page
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		//close the browser
       //text
	//String manu=driver.findElement(By.xpath("//strong[text()='Manufacturers']")).getText();
	//System.out.println(manu);
	//driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click()	; //(//a[contains(text(),'Digital downloads')])[1]
		//contain
	//driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]")).click()//
		driver.findElement(By.xpath("//input[contains(@class,'search-box-text ui-autocomplete-input')]")).sendKeys("laptop");
		Thread.sleep(5000);
	driver.close();
		 
		 
	}
	}
}
