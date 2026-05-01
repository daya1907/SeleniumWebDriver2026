package day12;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.tutorialspoint.com/selenium/practice/date-picker.php");
        driver.manage().window().maximize();

        // 1. Click date picker field
        driver.findElement(By.id("datetimepicker1")).click();
        Thread.sleep(1000);

        
        // 2. Select Year
        driver.findElement(By.xpath("//select[@class='flatpickr-monthDropdown-months']")).sendKeys("February");
        driver.findElement(By.xpath("//input[@class='numInput cur-year']")).clear();
        driver.findElement(By.xpath("//input[@class='numInput cur-year']")).sendKeys("2026");

        // 3. Select Day
       // driver.findElement(By.xpath("//span[@class='flatpickr-day' and text()='4']")).click();
        //Thread.sleep(500);

        // 4. Enter Time
        driver.findElement(By.xpath("//input[@class='numInput flatpickr-hour']")).clear();
        driver.findElement(By.xpath("//input[@class='numInput flatpickr-hour']")).sendKeys("9");

        driver.findElement(By.xpath("//input[@class='numInput flatpickr-minute']")).clear();
        driver.findElement(By.xpath("//input[@class='numInput flatpickr-minute']")).sendKeys("3");

        // 5. Confirm (click outside popup)
        driver.findElement(By.xpath("//label[text()='Date and Time Picker']")).click();

        System.out.println("Date & Time Selected Successfully!");
    }
}