package takeShreenshpt1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class newVirat {
	 public static void main(String[] args) throws IOException {

	        // Dynamic file name
	        LocalDateTime dateTime = LocalDateTime.now();
	        String dynamic = dateTime.toString().replaceAll(":", "-");
	        String fileName = "ProfilePic_" + dynamic + ".png";

	        // Launch browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

	        driver.get("https://x.com/imVkohli");

	        // Explicit wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	        // Profile image locator (stable XPath)
	        WebElement profilePic = wait.until( ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//img[@alt='Image']")
	            )
	        );
	        
	        TakesScreenshot tes=(TakesScreenshot)driver;
	    	File from=tes.getScreenshotAs(OutputType.FILE);
			File to=new File("C:\\seleinum\\com.crm.seleniumE7\\src\\ScreenShot22\\dwshome.png");
			FileHandler.copy(from, to);

	        // Take screenshot of element
	       // File src = profilePic.getScreenshotAs(OutputType.FILE);

	        // Save file
	    //    File dest = new File("./ss/" + fileName);
	      //     File dest=new File("./ss/"+fileName+".png");
	      //.copy(src, dest);

	        System.out.println("Screenshot saved: " + fileName);

	        driver.quit();
	    }
	}


