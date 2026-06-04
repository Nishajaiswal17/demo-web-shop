package DemoQspider1;


	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	public class Example3 { 
	    public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoapps.qspiders.com/ui/dragDrop");
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("//a[text()='Drag Multiple']")).click();
	        Thread.sleep(2000);
	        
	        Actions act = new Actions(driver);
	        
	        // Source elements
	        WebElement mobileCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
	        WebElement mobileCover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
	        WebElement mobileBox = driver.findElement(By.xpath("//div[text()='Mobile Accessories']/.."));
	        
	        // Ctrl + Click se dono ko select karo, phir drag karo
	        act.keyDown(Keys.CONTROL)
	           .click(mobileCharger)
	           .click(mobileCover)
	           .keyUp(Keys.CONTROL)
	           .dragAndDrop(mobileCharger, mobileBox) // kisi ek ko drag karoge to dono jayenge
	           .perform();
	           
	        Thread.sleep(2000);
	        
	        // Laptop wale bhi ek saath
	        WebElement laptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
	        WebElement laptopCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
	        WebElement laptopBox = driver.findElement(By.xpath("//div[text()='Laptop Accessories']/.."));
	        
	        act.keyDown(Keys.CONTROL)
	           .click(laptopCharger)
	           .click(laptopCover)
	           .keyUp(Keys.CONTROL)
	           .dragAndDrop(laptopCharger, laptopBox)
	           .perform();
	           
	        Thread.sleep(2000);
	        
	        System.out.println("Done: 2-2 items ek saath drop ho gaye");
	        driver.close();
	    }
	}


