package takeShreenshpt1;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;


public class Second {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.linkText("Simple Computer")).click();
        driver.findElement(By.id("product_attribute_75_5_31_96")).click();
        driver.findElement(By.id("product_attribute_75_6_32_99")).click();
        driver.findElement(By.id("product_attribute_75_3_33_103")).click();
        driver.findElement(By.id("product_attribute_75_8_35_107")).click();
        driver.findElement(By.id("add-to-cart-button-75")).click();
        Thread.sleep(2000);
        // Verify product added successfully
        String msg = driver.findElement(By.className("content")).getText();
        if (msg.contains("The product has been added")) {
            System.out.println("Product added successfully");
        } else {
        	String fileName = DymaincBAse.dynmaicnameWithdateAndTime("SimpleProduct");
        	 DymaincBAse.takeWebPAgeScreenshot(driver,".\\ss\\"+fileName+".png");
             driver.close();
             throw new Exception("\"Product added successfully\"");
        }
        driver.close();
    }
}


