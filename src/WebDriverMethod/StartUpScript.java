package WebDriverMethod;
import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	
	public static void main(String[]args) {
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//enter into dws page
		driver.get("https://demowebshop.tricentis.com/");
		//close the browser
		driver.close();

}
}

