package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.id("small-searchterms")).sendKeys("Shirts");
		//driver.findElement(By.cssSelector("input#https://demo.nopcommerce.com/")).sendKeys("T-shirts");
		
	}

}
