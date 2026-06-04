package takeShreenshpt1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class DynamicNAme {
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
	TakesScreenshot tes=(TakesScreenshot)driver;
	File from=tes.getScreenshotAs(OutputType.FILE);
	File to=new File("C:\\seleinum\\com.crm.seleniumE7\\src\\ss\\"+filename+".png");
	FileHandler.copy(from, to);
	


}
}
