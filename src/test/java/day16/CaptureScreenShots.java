package day16;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShots {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		/*
		//full screenshot 
		TakesScreenshot ts = (TakesScreenshot)driver;
		File soursefile = ts.getScreenshotAs(OutputType.FILE);
		File targetloc = new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		soursefile.renameTo(targetloc);a
		*/
		
		
		//JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement specificss = driver.findElement(By.xpath("(//div[@class='item-grid'])[2]"));
		File soursefile = specificss.getScreenshotAs(OutputType.FILE);
		File targetloc = new File(System.getProperty("user.dir")+"\\Screenshots\\featuresproduct.png");
		soursefile.renameTo(targetloc);

	}

}
