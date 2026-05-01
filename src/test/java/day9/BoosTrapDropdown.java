package day9;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BoosTrapDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jquery-az.com/tools/bs-icon-search.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.findElement(By.xpath("//select[@id='categoryFilter']")).click();
		

		//driver.findElement(By.xpath("//option[@value='Buttons and Controls']")).click();
		
		List<WebElement> options = driver.findElements(By.xpath("//select[@id='categoryFilter']/option"));
		//System.out.println("Number of options:"+ options.size());
		
		//Enhanced for loop 
		/*
		for(WebElement ops:options) 
		{
		
			System.out.println(ops.getText());
			
		}*/
		
		
		//select multiple options
		for(WebElement op: options)
		{
			String option =op.getText();
			if(option.equals("Messaging & Chat") || option.equals("Media Controls") || option.equals("Ecommerce"))
			{
				op.click();
				System.out.println(option);
			}
		}
		/*

		 // Step 2: Loop through options using index (1-based for XPath)
		        for (int i = 1; i <= options.size(); i++) {
		            
		            // Re-open dropdown each time
		            driver.findElement(By.xpath("//select[@id='categoryFilter']")).click();
		            
		            // Re-fetch option fresh from DOM
		            WebElement opt = driver.findElement(By.xpath("//select[@id='categoryFilter']/option[" + i + "]"));
		            
		            // Print option text
		            System.out.println("Clicking: " + opt.getText());
		            
		            // Click option
		            opt.click();
		            
		            Thread.sleep(1000); // just to observe selection
		        }
		        */
		       
		}

	}