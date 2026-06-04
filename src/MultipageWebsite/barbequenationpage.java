package MultipageWebsite;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class barbequenationpage {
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

					if (actual_url.equals("https://www.barbequenation.com/")) {
						Thread.sleep(3000);

						driver.findElement(By.xpath("//a[text()='Restaurants']")).click();
						Thread.sleep(6000);

						driver.findElement(By.xpath("//input[@placeholder='Search for restaurants']")).sendKeys("jaipur");
						Thread.sleep(4000);

					}
				}
			}

			driver.switchTo().window(parent);
			driver.close();

		}
	}
	
		