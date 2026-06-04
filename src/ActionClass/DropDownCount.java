package ActionClass;
 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.util.Random;

public class DropDownCount {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Static.html");

        Actions act = new Actions(driver);

        WebElement node = driver.findElement(By.id("node"));
        WebElement mongo = driver.findElement(By.id("mongo"));
        WebElement angular = driver.findElement(By.id("angular"));
        WebElement target = driver.findElement(By.id("droparea"));

        int nodeCount = 0, mongoCount = 0, angularCount = 0;

        Random r = new Random();

        for (int i = 0; i < 9; i++) {

            int num = r.nextInt(3); // 0,1,2

            if (num == 0) {
                act.dragAndDrop(node, target).perform();
                nodeCount++;
            }
            else if (num == 1) {
                act.dragAndDrop(mongo, target).perform();
                mongoCount++;
            }
            else {
                act.dragAndDrop(angular, target).perform();
                angularCount++;
            }

            Thread.sleep(1000);
        }

        System.out.println("Node: " + nodeCount);
        System.out.println("Mongo: " + mongoCount);
        System.out.println("Angular: " + angularCount);
        driver.close();
    }
}
		       
