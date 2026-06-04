package DemoQspider1;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	      public class Example2 {
	    public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToMultiple?sublist=3");
	        Thread.sleep(3000);
	        
	        Actions act = new Actions(driver);
	        
	        // 1. Laptop wale items ko Laptop Accessories me daalo
	        WebElement laptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
	        WebElement laptopCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
	        WebElement laptopBox = driver.findElement(By.xpath("//div[text()='Laptop Accessories']/.."));
	        
	        act.dragAndDrop(laptopCharger, laptopBox).perform();
	        Thread.sleep(1000);
	        act.dragAndDrop(laptopCover, laptopBox).perform();
	        Thread.sleep(1000);
	        
	        // 2. Mobile wale item ko Mobile Accessories me daalo
	        WebElement mobileCover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
	        WebElement mobileBox = driver.findElement(By.xpath("//div[text()='Mobile Accessories']/.."));
	        
	        act.dragAndDrop(mobileCover, mobileBox).perform();
	        Thread.sleep(2000);
	        
	        System.out.println("Done: Sab items apne box me drop ho gaye");
	        driver.close();
	    }
	}

