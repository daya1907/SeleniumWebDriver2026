
package day1;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignement {

    public static void main(String[] args) {
        
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        
        // Total number of links
        List<WebElement> links = driver.findElements(By.className("hrefch"));
        System.out.println("Total links: " + links.size());
        
        // Total number of images (FIXED)
        List<WebElement> images = driver.findElements(By.cssSelector(".card-img-top.img-fluid"));
        System.out.println("Total images: " + images.size());
        
        driver.close();
    }
}
