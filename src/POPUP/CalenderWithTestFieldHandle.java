package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

        import org.openqa.selenium.By;
    	import org.openqa.selenium.WebDriver;
    	import org.openqa.selenium.WebElement;
    	import org.openqa.selenium.chrome.ChromeDriver;
    	import org.openqa.selenium.support.ui.Select;

    	public class CalenderWithTestFieldHandle{
    	    public static void main(String[] args) throws InterruptedException {

    	        // Launch browser
    	        WebDriver driver = new ChromeDriver();

    	        // Open URL
    	        driver.get("https://demo.automationtesting.in/Datepicker.html");

    	        // Maximize window
    	        driver.manage().window().maximize();

    	        // Step 1: Click on DatePicker (Enabled one)
    	        driver.findElement(By.id("datepicker2")).click();
    	        Thread.sleep(2000);

    	        // Step 2: Select Month
    	        WebElement monthDropdown = driver.findElement(By.xpath("(//select[@class='datepick-month-year'])[1]"));
    	        Select month = new Select(monthDropdown);
    	        month.selectByVisibleText("December");
    	        Thread.sleep(3000);


    	        // Step 3: Select Year
    	        WebElement yearDropdown = driver.findElement(By.xpath("(//select[@class='datepick-month-year'])[2]"));
    	        Select year = new Select(yearDropdown);
    	      //  year.selectByVisibleText("2016");
    	        //  year.selectByIndex(12);
    	        year.selectByVisibleText("2002");
    	        Thread.sleep(3000);

    	        // Step 4: Select Date (17)
    	        String date = "17";
    	        driver.findElement(By.xpath("//a[text()='" + date + "']")).click();

    	        // Wait for 3 seconds (just to see result)
    	        Thread.sleep(3000);

    	        // Close browser
    	        driver.quit();
    	    }
    	}
