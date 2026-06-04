package UtitlyClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Highestproductprice extends Base{

            public static void main(String[]args) throws InterruptedException {

        		precondtiton();
        		login();
	  
	        driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	        Thread.sleep(1000);

	        // Adding products into shopping cart//
	        driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
	        driver.findElement(By.className("ico-cart")).click();

	        // Identifying the products having highest price//
	        List<WebElement> item = driver.findElements(By.className("product-subtotal"));
	        double max = 0;
	        int index = 0;
	        for (int i = 0; i < item.size(); i++) {
	            // Get item price//
	            String priceText = item.get(i).getText();
	            priceText = priceText.replace("$", "").replace(",", ""); // Comma bhi hata diya
	            double price = Double.parseDouble(priceText);

	            if (price > max) {
	                max = price;
	                index = i;
	            }
	        }
	        Thread.sleep(1000);

	        // Removing the product having highest price and updating the cart//
	        driver.findElements(By.name("removefromcart")).get(index).click();
	        Thread.sleep(1000);
	        driver.findElement(By.name("updatecart")).click();
	        Thread.sleep(1000);
            }
}