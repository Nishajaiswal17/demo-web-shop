package VerifyTheElementBasdOnrequied;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementoBeDisplayed {
	public static void main(String[]args) throws Exception {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://www.myntra.com/");
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
			WebElement genz=driver.findElement(By.xpath("(//a[text()='Genz'])[1]"));
			Actions act=new Actions(driver);
			act.moveToElement(genz).perform();
			WebElement tshirt=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Track pants Under ₹699']")));
			if(tshirt.isDisplayed()) {
				System.out.println("test case is pass and tshirt is displayed");
			}
			else {
				driver.close();
				throw new Exception("test case is fail and tshirt is not displayed");
			}
			

}
}
