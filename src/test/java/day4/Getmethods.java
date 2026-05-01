package day4;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getmethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		
		//get methods
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		//title
		
		System.out.println(driver.getTitle());
		
		//url of page
		
		System.out.println(driver.getCurrentUrl());
		
		//get page source
		
		System.out.println(driver.getPageSource());

		//getwindowhandle
		
		String windoid = driver.getWindowHandle();
		System.out.println("WindoID: "+ windoid);
		
		//returns id's
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String> windowids = driver.getWindowHandles();
		System.out.println("Windoids : "+  windowids);
	}

}
