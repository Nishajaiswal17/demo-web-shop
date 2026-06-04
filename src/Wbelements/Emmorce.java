package Wbelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Emmorce {
	public static void main(String[]args)throws InterruptedException  {

		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    Thread.sleep(2000);
	      List<WebElement> links = driver.findElements(
	                    By.xpath("//div[@class='column follow-us']//a")
	            );

	            
	            for (int i = 0; i < links.size(); i++) {

	                
	                links = driver.findElements(
	                        By.xpath("//div[@class='column follow-us']//a")
	                        
	                        
	                );
	                

	                String linkText = links.get(i).getText();
	                System.out.println("Clicking on: " + linkText);

	                links.get(i).click();
	                Thread.sleep(2000);

	               
	                driver.navigate().back();
	                Thread.sleep(2000);
	            }

	            driver.quit();
	        }
	    }



