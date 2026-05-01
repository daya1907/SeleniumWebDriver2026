package day7;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlecheckBoxes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		// select check box
		/*
		 * WebElement checkbox = driver.findElement(By.xpath("//input[@id='sunday']"));
		 * System.out.println("before selecting...."+ checkbox.isSelected());
		 * checkbox.click();
		 * 
		 * System.out.println("After selecting...."+ checkbox.isSelected());
		 * 
		 * List<WebElement> tags= driver.findElements(By.tagName("label"));
		 * System.out.println(tags.size());
		 * 
		 */

		// selecting multiple check boxes
		
		List<WebElement> checkboxes = driver
				.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Number of checkbxes :" + checkboxes.size());
		/*
		for (int i = 0; i <= checkboxes.size() - 1; i++)

		{
			checkboxes.get(i).click();

		}
		
		//inhansed for loop
		
		for(WebElement chkbox:checkboxes)
		{
			chkbox.click();
		}
		
		//Select last 3 check boxes 
		//total no of check boxes - how may do you want to select 
		//7-4=3
		
		for(int i=4; i<checkboxes.size(); i++)
		{
			checkboxes.get(i).click();
		}*/
		
		//select first 3 checkboxes
		/*
		for(int i=0; i<3;i++)
		{
			checkboxes.get(i).click();
		}*/
		
		//select specific checkboxes
		
		for(int i = 0; i<checkboxes.size();i++)
		{
			if(i==1 || i==5 ||i==6)
			{
			checkboxes.get(i).click();
			}
		}
	}

}
