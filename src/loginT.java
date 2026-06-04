import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginT {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://shoppersstack.com/");
		Thread.sleep(2000);
	

}
}