package UtitlyClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBroswer {
	public static void main(String[]args) {
		
		String browser="firefox";
		if(browser.equalsIgnoreCase("chrome")) {
			ChromeDriver driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			FirefoxDriver driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			EdgeDriver driver=new EdgeDriver();
		}
		else {
			ChromeDriver driver=new ChromeDriver();
		}
	}

}
