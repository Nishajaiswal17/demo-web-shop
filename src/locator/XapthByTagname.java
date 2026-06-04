package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XapthByTagname {
	public static void main(String[]args) throws InterruptedException {
      ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/digital-downloads");
	Thread.sleep(2000);
	// WebElement newletter=driver.findElement(By.xpath("(//strong)[4]"));//
	// WebElement pric2=driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div[3]/div/span"));//
	WebElement  Music  =driver.findElement(By.xpath("(//a[text()='Music 2'])[2]/../following-sibling::div[3]/div/span"));
	WebElement Music2=driver.findElement(By.xpath("(//a[text()='Music 2'])/../following-sibling::div[3]/div/span"));
	 System.out.println(Music2.getText());
	 Thread.sleep(2000);
	 driver.close();
                                   

}
}
