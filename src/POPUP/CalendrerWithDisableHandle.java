package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendrerWithDisableHandle {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		
		Thread.sleep(2000);
		driver.findElement(By.id("datepicker1")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//td[@data-month='3']/a[text()='1']")).click();

}
}
