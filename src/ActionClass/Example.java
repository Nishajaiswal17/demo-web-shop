package ActionClass;
  import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	public class Example {
	    public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.automationtesting.in/Static.html");
	        Thread.sleep(2000);
	        
	        Actions act = new Actions(driver);
	        WebElement source1 = driver.findElement(By.id("angular"));
	        WebElement source2 = driver.findElement(By.id("mongo"));
	        WebElement source3 = driver.findElement(By.id("node"));
	        WebElement target = driver.findElement(By.id("droparea"));

	        int source1Count = 0;
	        int source2Count = 0;
	        int source3Count = 0;
	        
	        for (int i = 0; i < 3; i++) {
	            act.dragAndDrop(source1, target).perform();
	            source1Count++;
	            Thread.sleep(1000);

	            act.dragAndDrop(source2, target).perform();
	            source2Count++;
	            Thread.sleep(1000);

	            act.dragAndDrop(source3, target).perform();
	            source3Count++;
	            Thread.sleep(1000);
	        }
	        
	        System.out.println("S Count = " + source1Count);
	        System.out.println("AT Count = " + source2Count);
	        System.out.println("Se Count = "+source3Count);
	    }
	}