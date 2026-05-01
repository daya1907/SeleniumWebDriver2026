package day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement dropdownele = driver.findElement(By.xpath("//select[@id='country']"));
		
		Select dropdoen = new Select(dropdownele);
		//dropdoen.selectByVisibleText("India");
		//dropdoen.selectByValue("japan");
		
		
		List<WebElement>options = dropdoen.getOptions();
		System.out.println(options.size());
		//Enhanced for loop
		
		for(WebElement op:options)
		{
			System.out.println(op.getText());
		}
		
	}

}
