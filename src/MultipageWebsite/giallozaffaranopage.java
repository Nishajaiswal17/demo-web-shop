package MultipageWebsite;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class giallozaffaranopage {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	     driver.get("file:///C:/Users/admin/Downloads/MultipleWindow%20(1).html");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[contains(@value,'Open Food Sites')]")).click();
		 Thread.sleep(8000);
		 String parent = driver.getWindowHandle();
			Set<String> allWindows = driver.getWindowHandles();

			for (String w : allWindows) {

				if (!w.equals(parent)) {
					driver.switchTo().window(w); // child window

					String actual_url = driver.getCurrentUrl();

					if (actual_url.equals("https://www.giallozafferano.com/")) {
						Thread.sleep(3000);

						driver.findElement(By.id("gz-header-search-input")).sendKeys("pasta");
						Thread.sleep(3000);

			
						

					}
				}
			}

			
			driver.close();
	}

}
