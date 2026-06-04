package locator;
	import org.openqa.selenium.By;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class BYtext {
		public static void main(String[]args)throws InterruptedException  {
			//open the browser
			
			
			
			ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(3000);
			//linked text
			driver.findElement(By.linkText("Shopping cart")).click();
			//partiallinktext
			driver.findElement(By.partialLinkText("Shopping")).click();

}
	}

	
	
	