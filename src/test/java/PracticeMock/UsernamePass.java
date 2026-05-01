package PracticeMock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsernamePass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
        
        driver.findElement(By.name("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();
        


     // Get the title text after login
             String actualTitle = driver.findElement(By.tagName("h1")).getText();

             if (actualTitle.equals("Logged In Successfully")) {
                 System.out.println("✔ Test Passed: Title matched!");
             } else {
                 System.out.println("❌ Test Failed: Title not matched. Actual title: " + actualTitle);
             }

	}

}
