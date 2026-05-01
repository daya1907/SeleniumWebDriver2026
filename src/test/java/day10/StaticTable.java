package day10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();

		 System.out.println("print rows count :" + rows); // 7

		 
		// int cols =
		// int cols=
		//driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		// int cols = driver.findElements(By.tagName("Th")).size();
		System.out.println("Total no of cols: " + cols);

		// read data from table

		String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(bookname);

		// read data from all the rows and clm
		/*
		 * for (int r = 2; r <= rows; r++) { for (int c = 1; c <= cols; c++) { String
		 * values = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r +
		 * "]//td[" + c + "]")) .getText(); System.out.print(values + " "); }
		 * System.out.println(); }
		 */

		for (int r = 2; r <= rows; r++) {
			for (int c = 1; c <= cols; c++) {
				String values = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[" + c + "]"))
						.getText();
				System.out.print(values + " ");
			}
				System.out.println();

		}

	}

}
