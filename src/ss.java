
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ss {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("http://shoppersstack.com/");

       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));

        // 🔹 Login button visible hone ka wait
        WebElement loginBtn = wait1.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Login']"))
        );
        loginBtn.click();

        // 🔹 Create Account visible hone ka wait
        WebElement createAcc = wait1.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Create Account']"))
        );



    }
}