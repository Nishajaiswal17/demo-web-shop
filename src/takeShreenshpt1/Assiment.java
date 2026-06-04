package takeShreenshpt1;

import org.openqa.selenium.chrome.ChromeDriver;

	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.io.FileHandler;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import java.io.File;
	import java.io.IOException;
	import java.time.Duration;
	import java.time.LocalDateTime;

	public class Assiment {
	    public static void main(String[] args) throws IOException {
	        
	        String dynamic = LocalDateTime.now().toString().replaceAll(":", "-");
	        String fileName = "ProfilePic_" + dynamic;
	        
	        WebDriver driver = new ChromeDriver();
	        try {
	            driver.manage().window().maximize();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	            driver.get("https://x.com/TheDeverakonda");
	            
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	            WebElement profilePic = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//img[contains(@alt,'Profile photo') or contains(@src,'profile_images')]")
	            ));
	            
	            File dir = new File("./ScreenShot");
	            if (!dir.exists()) {
	                dir.mkdir();
	            }
	            
	            File from = profilePic.getScreenshotAs(OutputType.FILE);
	            File to = new File("./ScreenShot/" + fileName + ".png");
	            FileHandler.copy(from, to);
	            
	            System.out.println("Screenshot saved: " + to.getAbsolutePath());
	            
	        } finally {
	            driver.quit();
	        }
	    }
	

}

