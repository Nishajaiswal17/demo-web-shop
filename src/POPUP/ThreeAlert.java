package POPUP;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThreeAlert {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html ");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@class='analystic'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		Alert alt=driver.switchTo().alert();
		alt.sendKeys("nisha");
		System.out.println(alt.getText());
		Thread.sleep(1000);
		alt.accept();
		driver.quit();
		
		
	

}
}
