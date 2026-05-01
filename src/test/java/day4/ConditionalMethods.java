package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// get methods
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		//Thread.sleep(5000);

		// isDispled

		// WebElement logoid = driver.findElement(By.xpath("//img[@alt='nopCommerce demo
		// store']"));
		// System.out.println(logo.isDisplayed());

		boolean logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		System.out.println("logo: " + logo);

		// is Enabled

		boolean status = driver.findElement(By.xpath("//input[@id='small-searchterms']")).isEnabled();
		System.out.println("is enabled : " + status);
		
		
		//is selected
		
		WebElement male_id = driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_id = driver.findElement(By.xpath("//input[@id='gender-female']"));
		
		System.out.println("Before Selecting......");
		System.out.println(male_id.isSelected());
		System.out.println(female_id.isSelected());
		
		System.out.println("After Selecting......");
		female_id.click();
		
		System.out.println(male_id.isSelected());
		System.out.println(female_id.isSelected());
		
	}

}
