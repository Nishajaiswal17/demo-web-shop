package XpathAssigement;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoppingCardXpth {
	public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(3000);
        driver.findElement(By.xpath("html/body/div[4]/div/div/div/div/ul/li[3]/a/span[1]")).click();

}
}
