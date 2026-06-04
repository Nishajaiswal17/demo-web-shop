package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktext {
	public static void main(String[]args)throws InterruptedException  {
		ChromeDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     Thread.sleep(5000);
	     driver.findElement(By.linkText("Register")).click();
	     driver.close();
	     

}
}
