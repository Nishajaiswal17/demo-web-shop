package XpathAssigement;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[4]/div/div/div/div/ul/li[2]/a")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("html/body/div[4]/div/div/div[3]/form/input")).sendKeys("laptop");
        Thread.sleep(3000);
        driver.findElement(By.xpath("html/body/div[4]/div/div/div[3]/form/input[2]")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[2]/a")).click();
        driver.close();

}
	
}
