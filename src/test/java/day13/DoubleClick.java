package day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) {

		 WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
	        driver.manage().window().maximize();
	        driver.switchTo().frame(0);
	        
	        WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));
	        WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
	        WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));

	        box1.clear();
	        
	        box1.sendKeys("Helloooooo ");
	        
	        //double click 
	        
	        Actions act = new Actions(driver);
	        act.doubleClick(button).perform();
	        
	        String text = box2.getText();
	        
	        System.out.println("capture value :"+ text);
	}

}
