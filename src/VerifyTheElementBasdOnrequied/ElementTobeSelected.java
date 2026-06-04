package VerifyTheElementBasdOnrequied;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementTobeSelected {
	public static void main(String[]args) {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement excellent=driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		if(excellent.isSelected()) {
			System.out.println("testcase is pass and selected button");
		}
		else {
			driver.close();
			System.out.println("testcase is fail and not selected  button");
		}
		driver.close();
		

}
}
