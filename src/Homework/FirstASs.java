package Homework;

	import java.util.List;
	import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebElement;

	public class FirstASs {
	    private static final String[] Childs = null;

		public static void main(String[] args) throws InterruptedException {

	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/");
	        Thread.sleep(3000);

	        Actions act = new Actions(driver);

	        // total links count
	        List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));

	        for (WebElement web : links) {
	            act.scrollToElement(web).perform();

	            // CTRL + Click (new tab)
	            act.keyDown(Keys.CONTROL).click(web).keyUp(Keys.CONTROL).perform();
	            Thread.sleep(1000);
	        }

	       

	        Set<String>childs=driver.getWindowHandles();
	        System.out.println(childs);
	        
	        for(String str:childs) {
	        	driver.switchTo().window(str);
	        	String actual_url=driver.getCurrentUrl();
	           	Object youtube_url = "https://www.youtube.com/user/nopCommerce";
	            	Object Twitter_url="https://twitter.com/nopCommerce";
	            	Object RSS_url="https://demowebshop.tricentis.com/news/rss/1 ";
	            	Object google_url="https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
	  
	            	Object facebook_url="https://www.facebook.com/nopCommerce";
	        		if(actual_url.equals(youtube_url)) {
	            		Thread.sleep(2000);
	            	  driver.findElement(By.name("search_query")).sendKeys("mrbeast");
	            	  Thread.sleep(3000);
	            
	            	 driver.findElement(By.xpath("(//span[@class='ytIconWrapperHost']/span/div)[1]")).click();
	          
	            	  Thread.sleep(2000);
	            	}
	        		else if(actual_url.equals(facebook_url)) {
	        			Thread.sleep(2000);
	        			driver.findElement(By.xpath("//input[contains(@id,'_r_')]")).sendKeys("999999977");
	        	        driver.findElement(By.xpath("(//input[contains(@id,'_r_')])[2]")).sendKeys("nisha@123");
	        			Thread.sleep(3000);
	        			
	        		}
	        		else if(actual_url.equals(google_url)){
	        			
	        	WebElement act1= driver.findElement(By.xpath("//a[text()='Google Help']"));
	        			 Actions act2=new Actions(driver);
	        act2.scrollToElement(act1).perform();
	        act1.click();
	        			 Thread.sleep(4000);
	        		
	        		}
	        		else if(actual_url.equals(Twitter_url)) {
	        			WebElement iframe = driver.findElement(By.xpath("//iframe[@title='signup']"));

	        			
	        			driver.switchTo().frame(iframe);

	        		
	        			driver.findElement(By.name("name")).sendKeys("Test");

	        
	        			driver.switchTo().defaultContent();
	        			
	        			
	        }
	        		   
	        		driver.close();
	        			
	        
	        }
		}
	}
		         

	            
	        
	        
	   
	    
	    
	    
	        
	        
	        
	        
	    
	            
	            