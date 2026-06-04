package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement; class ClassLocator {
	//  //a,,ctorl+f//
	//[ attrube=atutt]//
	
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//WebElement register=driver.findElement(By.className("ico-register"));//
			//	register.click();//
		WebElement sreachButton=driver.findElement(By.tagName("button-1" ));
		sreachButton.click();		
				
		WebElement sreachButton2=driver.findElement(By.className("button-1" ));
		sreachButton.click();
		
		driver.close();
	}

}
