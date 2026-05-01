package day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class InterviewPractice {
	

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/"); 	
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		
		//Click on registration page
		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		//filling all the info for login page
		
		driver.findElement(By.id("input-firstname")).sendKeys("daya");
		driver.findElement(By.id("input-lastname")).sendKeys("gIK");
		driver.findElement(By.id("input-email")).sendKeys("dayaG1936@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("9876543211");
		driver.findElement(By.id("input-password")).sendKeys("daya8765");
		driver.findElement(By.id("input-confirm")).sendKeys("daya8765");
		driver.findElement(By.name("newsletter")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		
		

	}
	

}

