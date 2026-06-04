package food;

import org.openqa.selenium.chrome.ChromeDriver;

public class binkit {
	public static void main(String[]args)throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/?srsltid=AfmBOooItTSWWVXS3ujxNtcaqrV4Sf6HPBwCiwPSvJ3MSPBsjweK0mx9");
		driver.close();
		Thread.sleep(5000);
	

}
}
