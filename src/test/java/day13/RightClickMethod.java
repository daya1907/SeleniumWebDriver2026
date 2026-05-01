package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickMethod {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		
		//get methods
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		WebElement button = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		WebElement pastebtn = driver.findElement(By.xpath("//span[normalize-space()='Paste']"));
		Actions act = new Actions(driver);
		
		//act.moveToElement(button).moveToElement(pastebtn).build().perform();
		act.contextClick(button).contextClick(pastebtn).perform();
		
		//close alert box
		driver.switchTo().alert().accept();
	}

}
