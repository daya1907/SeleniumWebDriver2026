package day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTablePractice {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		int totalPages = 4;

		/*
		 * String text =
		 * driver.findElement(By.xpath("//table[@id='productTable']//tbody")).getText();
		 * //int
		 * total_pages=Integer.parseInt(text.substring(text.indexOf("(")+1,text.indexOf(
		 * "Pages")-1)); System.out.println("Total pages :"+ text);
		 * 
		 * for(int p=1; p<=4;p++) {
		 * 
		 * }
		 */

		// Loop through all pages
		for (int p = 1; p <= totalPages; p++) {

			// Click page number
			driver.findElement(By.xpath("//ul[@id='pagination']//li["+p+"]")).click();
			Thread.sleep(1000);

			System.out.println("===== PAGE " + p + " =====");

			// Get all rows on the page
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr"));
			int rowCount = rows.size();
			

			// Loop through each row
			for (int r = 1; r <= rowCount; r++) {

				// Read each column (4 columns in table)
				for (int c = 1; c <= 4; c++) {
					String data = driver
							.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td["+c+"]"))
							.getText();

					System.out.print(data + " | ");
				}

				// Click checkbox
				WebElement checkbox = driver.findElement(
						By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//input[@type='checkbox']"));
				checkbox.click();

				System.out.println(); // new line
			}
		}

		driver.quit();
	}
}
