package DemoQspider1;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	public class Example {
	    public static void main(String[] args) throws InterruptedException {
	        ChromeDriver driver=new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
	        Thread.sleep(2000);
	        //Mouse Action
	        
	        Actions act=new Actions(driver);
	        WebElement source1 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
	        WebElement target1 = driver.findElement(By.xpath("/html/body/div/div/div[2]/div/section/main/section/article/aside/div/aside/div/div/div/section[2]/div"));
	        WebElement source2=driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
	        Thread.sleep(3000);
	        act.dragAndDrop(source1, target1).perform();
	        act.dragAndDrop(source2, target1).perform();

	        WebElement source3 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
	        WebElement source4 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
	        Thread.sleep(1000);
	        WebElement target2 = driver.findElement(By.xpath("/html/body/div/div/div[2]/div/section/main/section/article/aside/div/aside/div/div/div/section[2]/div[2]"));
	        Thread.sleep(2000);
	        act.dragAndDrop(source3, target2).perform();
	        act.dragAndDrop(source4, target2).perform();
	    }
	}


