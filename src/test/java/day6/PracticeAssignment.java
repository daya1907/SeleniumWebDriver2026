package day6;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeAssignment {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		// Implicit wait declaration
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		WebElement input = driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
		input.sendKeys("Selenium");

		driver.findElement(By.xpath("//input[@type='submit']")).click();

		List<WebElement> resultLinks = driver.findElements(By.cssSelector("#Wikipedia1_wikipedia-search-results a"));

		System.out.println("Result links found: " + resultLinks.size());

		// Click each result link using a for-loop (open each in a NEW TAB for
		// stability)

		String parentHandle = driver.getWindowHandle();

		List<String> hrefs = new ArrayList<>();
		for (WebElement link : resultLinks) {
			String href = link.getAttribute("href");
			if (href != null && !href.isBlank()) {
				hrefs.add(href);
			}
		}

		for (String href : hrefs) {
			driver.switchTo().newWindow(WindowType.TAB);
			driver.get(href);
			System.out.println("Opened: " + driver.getTitle() + " | " + driver.getCurrentUrl());
		}

		//get window ID's for every browser window

		
		java.util.Set<String> handles = driver.getWindowHandles();

		System.out.println("\n=== All Window Handles (IDs) ===");
		for (String handle : handles) {
			System.out.println(handle);
		}
		
Set<String>windoids = driver.getWindowHandles();
		
		for(String winid: windoids)
		{
			String title = driver.switchTo().window(winid).getCurrentUrl();
			System.out.println(title);
			
			if(title.equals("https://en.wikipedia.org/wiki/Selenium_in_biology"))
			{
				driver.close();
			}
		}

	}

}
