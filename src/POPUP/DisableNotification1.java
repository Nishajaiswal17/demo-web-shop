package POPUP;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.interactions.Actions;

	public class DisableNotification1 {

	    public static void main(String[] args) throws InterruptedException {

	        //  Disable notifications
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-notifications");

	        WebDriver driver = new ChromeDriver(options);
	        driver.manage().window().maximize();

	        driver.get("https://www.easemytrip.com/");

	        Thread.sleep(3000);

	     
	        Actions act = new Actions(driver);

	   
	        WebElement menu = driver.findElement(By.xpath("//span[text()='Flights']"));
	        act.moveToElement(menu).click().perform();

	        
	        driver.quit();
	    }
	}


