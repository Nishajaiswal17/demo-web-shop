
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

public class WebElementScreenshot {
	public static void main(String[]args) throws IOException {
	LocalDateTime datetime=LocalDateTime.now();
	String dynamic=datetime.toString().replaceAll(":", "-");
	System.out.println(dynamic);
	String filename="dwspage"+dynamic;
	System.out.println(filename);
        WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
       driver.get("https://demowebshop.tricentis.com/");
   //
       
       TakesScreenshot tes=(TakesScreenshot)driver;
   WebElement demo=driver.findElement(By.xpath("//div[@class='header-logo']"));
   File from=demo.getScreenshotAs(OutputType.FILE);
  File to=new File("./ss/"+filename+".png");
     FileHandler.copy(from, to);

}
}


