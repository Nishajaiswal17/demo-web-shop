package VerifyTheElementBasdOnrequied;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataToBEPresentINsideEelement {
	public static void main(String[]args) {
		String Expected_data="Computer";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://demowebshop.tricentis.com/");
			
			WebElement sreachfield=driver.findElement(By.id("small-searchterms"));
			sreachfield.sendKeys(Expected_data);
			String Actual_data=sreachfield.getAttribute("value");
			if(Expected_data.equals(Actual_data)) {
				System.out.println("test case is pass and data adding is sucessful");
			}
			else {
				System.out.println("test case is fail and data adding is unscessful");
			}
			
			
			

}
}

