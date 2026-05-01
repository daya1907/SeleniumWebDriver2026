package PracticeMock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nigativetestcases {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
        
        driver.findElement(By.name("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Passwoord123");
        driver.findElement(By.id("submit")).click();
        
        String title = driver.findElement(By.id("error")).getText();
        		if(title.equals("Your username is invalid!"))
        		{
        			System.out.println("Invalid id and password");
        		}
        		else
        		{	
        			System.out.println("login sucessfully"+ title);
        		}


	}

}
