package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		//validate title of page
		
		String act_title = driver.getTitle();
		if(act_title.equals("Google"))
		{
			System.out.println("Title is correct:"+ act_title);
		}
		else
		{
			System.out.println("wirng titile");
		}
		
		driver.close();
		
	}

}
