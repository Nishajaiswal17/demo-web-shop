
package takeShreenshpt1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WEbpagescreenshot {
	public static void main(String[]args) throws IOException {
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get("https://demowebshop.tricentis.com/");
//		TakesScreenshot tes=(TakesScreenshot)driver;
//		File from=tes.getScreenshotAs(OutputType.FILE);
//		File to=new File("C:\\seleinum\\com.crm.seleniumE7\\src\\ScreenShot22\\dwshome.png");
//		FileHandler.copy(from, to);
		
	//	driver.close();
		
		
		//ChromeDriver With:-
		
		ChromeDriver driver1 =new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver1.get("https://demowebshop.tricentis.com/");
		File from1=driver1.getScreenshotAs(OutputType.FILE);
		File to1=new File("C:\\\\seleinum\\\\com.crm.seleniumE7\\\\src\\\\ScreenShot22\\\\dwshome1.png");
		FileHandler.copy(from1, to1);
		
		
	}

	
}
