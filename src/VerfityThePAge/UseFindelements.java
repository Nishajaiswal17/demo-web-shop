package VerfityThePAge;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UseFindelements {
	public static void main(String[]args)throws Exception  {
	
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(2000);
    List<WebElement>poll=driver.findElements(By.xpath("//strong[text()='Community poll']"));
   // if(poll.size()>0) {
    	System.out.println("i am dws page");
    	
  //  }//
  //  else {
    //	driver.close();
   // 	throw new Exception(" i am not dws page");}
    //
   // driver.close();//
    if(poll.isEmpty()) {
    	
    	throw new Exception(" i am not dws page");
    }
    else {
    	System.out.println("i am dws page");
    	
    	
    	
}

}
}
