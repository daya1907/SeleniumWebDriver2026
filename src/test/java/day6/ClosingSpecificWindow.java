package day6;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificWindow {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String>windoids = driver.getWindowHandles();
		
		for(String winid: windoids)
		{
			String title = driver.switchTo().window(winid).getTitle();
			System.out.println(title);
			
			if(title.equals("Human Resources Management Software | HRMS | OrangeHRM"))
			{
				driver.close();
			}
		}

			

	}

}
