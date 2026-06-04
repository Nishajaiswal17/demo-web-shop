package Assmemt;

import org.openqa.selenium.chrome.ChromeDriver;

public class Meesho {
	public static void main(String[]args) {
		
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//enter into webpage
		driver.get("https://www.meesho.com/");
		//close the browser
		driver.close();
		
	}
	

}
