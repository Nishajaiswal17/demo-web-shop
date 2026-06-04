package VerifyTheElementBasdOnrequied;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class elementTobePresent {
	public static void main(String[]args)  throws Exception{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://demowebshop.tricentis.com/");
			driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]  ")).click();
			driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
			driver.findElement(By.className("ico-cart")).click();
			List<WebElement>album3rd=driver.findElements(By.xpath("//a[text()='3rd Album']"));
			if(album3rd.size()>0) {
				System.out.println("test case is pass and there is no defet");
			}
			else {
				driver.close();
				throw new Exception("test is fail and there is defect ");
			}
			driver.close();
		

}
}
