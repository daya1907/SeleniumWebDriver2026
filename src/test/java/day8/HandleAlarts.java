package day8;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlarts {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		/*
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Alert myalert = driver.switchTo().alert();
		myalert.accept();

		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(5000);
		Alert alarts= driver.switchTo().alert();
		alarts.dismiss();
		
		//promt alert - input box
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert alrt = driver.switchTo().alert();
		System.out.println("print alert msg:" + alrt.getText());
		alrt.accept();
		*/
		
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert alrt = driver.switchTo().alert();
		System.out.println("print alert: "+ alrt.getText());
		alrt.sendKeys("john");
		alrt.accept();
		
		String res =driver.findElement(By.xpath("//p[@id='result']")).getText();
		if(res.contains("john"))
		{
			System.out.println("test case is passed:");
		}
		else
		{
			System.out.println("Test case is failed:");
		}
					
	}

}
