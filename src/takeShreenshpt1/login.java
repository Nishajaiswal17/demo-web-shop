package takeShreenshpt1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


public class login {
	
	private static Object Javautility;

	public static void main(String[]args)  throws Exception{
		String Excepted_url = "https://demowebshop.tricentis.com/";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
            driver.findElement(By.className("ico-login")).click();
		 Thread.sleep(5000);
		driver.findElement(By.id("Email")).sendKeys("jaiswalnisha283@gmail.com");
		 Thread.sleep(5000);
		 
		driver.findElement(By.id("Password")).sendKeys("nisha@9200318603");
		 Thread.sleep(5000);
		driver.findElement(By.id("RememberMe")).click();
		 Thread.sleep(5000);
			driver.findElement(By.className("login-button")).click();
			Thread.sleep(2000);
			
			String actual_url=driver.getCurrentUrl();
			if(Excepted_url.equals(actual_url)) {
				System.out.println("login is sucessful");
			}
			else {
		
				String fileName= DymaincBAse.dynmaicnameWithdateAndTime("login");
				 DymaincBAse.takeWebPAgeScreenshot(driver,"./ss/"+fileName+".png");
				driver.close();
				throw new Exception("login is unsucess");
			}
			driver.close();
			

	
}
}
