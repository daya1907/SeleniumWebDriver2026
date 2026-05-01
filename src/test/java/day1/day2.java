package day1;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class day2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		try {
			// 2) Open URL
			driver.get("https://www.opencart.com/");

			// 3) Verify page title
			String expectedTitle = "Your Store";
			String actualTitle = driver.getTitle();
			if (expectedTitle.equals(actualTitle)) {
				System.out.println("✔ Title matched: " + actualTitle);
			} else {
				System.out.println("✘ Title mismatch! Actual: " + actualTitle);
			}

			// 4) Find ALL LINKS and print text + URL
			List<WebElement> allLinks = driver.findElements(By.tagName("a"));
			System.out.println("Total links on page: " + allLinks.size());
			for (WebElement link : allLinks) {
				String text = link.getText().trim();
				String href = link.getAttribute("href");
				// Print only meaningful links
				if (href != null && !href.isBlank()) {
					System.out.println("Link Text: " + (text.isEmpty() ? "(no text)" : text));
					System.out.println("URL      : " + href);
					System.out.println("----------");
				}
			}

			// 5) Demonstrate multiple locator strategies on OpenCart

			// --- By.id (the search container div has id='search')
			WebElement searchContainer = driver.findElement(By.id("search"));
			System.out.println("Search container displayed? " + searchContainer.isDisplayed());

			// --- By.name (the input inside search has name='search')
			WebElement searchInput = driver.findElement(By.name("search"));
			System.out.println("Search input enabled? " + searchInput.isEnabled());

			// --- By.className (product cards use class 'product-thumb' on listing pages;
			// may be 0 on home)
			List<WebElement> productThumbs = driver.findElements(By.className("product-thumb"));
			System.out.println("Product cards visible on current page: " + productThumbs.size());

			// --- By.linkText (top menu link 'Desktops')
			WebElement desktopsLink = driver.findElement(By.linkText("Desktops"));
			System.out.println("Found menu link by linkText: " + desktopsLink.getText());

			// --- By.partialLinkText (e.g., 'Laptops & Notebooks' -> 'Laptops')
			WebElement laptopsPartial = driver.findElement(By.partialLinkText("Laptops"));
			System.out.println("Found menu link by partialLinkText: " + laptopsPartial.getText());

			// --- By.cssSelector (header 'My Account' link in top bar)
			WebElement myAccount = driver.findElement(
					By.cssSelector("#top-links a[title='My Account'], #top-links a[aria-label='My Account']"));
			System.out.println("My Account text: " + myAccount.getText().trim());

			// --- By.xpath (main H1 on the homepage)
			WebElement mainHeading = driver.findElement(By.xpath("//h1[contains(normalize-space(), 'Your Store')]"));
			System.out.println("Main heading text: " + mainHeading.getText().trim());

			// 6) Simple functional flow: Search "Mac" and validate results contain
			// "MacBook"
			searchInput.clear();
			searchInput.sendKeys("Mac");
			searchInput.sendKeys(Keys.ENTER);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.or(ExpectedConditions.titleContains("Search"),
					ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-thumb"))));

			// List products after search
			List<WebElement> results = driver.findElements(By.cssSelector(
					".product-thumb .description h4 a, .product-thumb h4 a, .product-thumb .caption h4 a"));
			System.out.println("Search results found: " + results.size());
			for (WebElement r : results) {
				System.out.println("Result: " + r.getText().trim());
			}

			// Dynamic XPath using a variable (e.g., verify 'MacBook' link exists)
			String productName = "MacBook";
			List<WebElement> macbookLinks = driver
					.findElements(By.xpath("//a[normalize-space()='" + productName + "']"));

			if (!macbookLinks.isEmpty()) {
				System.out.println("✔ Product found in results: " + productName);
			} else {
				System.out.println("✘ Product NOT found in results: " + productName);
			}

			// Optional: click the product and verify product page
			if (!macbookLinks.isEmpty()) {
				macbookLinks.get(0).click();
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content h1")));
				String productH1 = driver.findElement(By.cssSelector("#content h1")).getText().trim();
				System.out.println("Opened product page H1: " + productH1);
			}

			// 7) Bonus checks (safe syntax demo; elements may or may not exist)
			// isSelected() generally applies to checkboxes/radios; homepage may not have
			// them.
			try {
				WebElement newsletterCheckbox = driver.findElement(By.cssSelector("input[type='checkbox']"));
				System.out.println("Any checkbox selected? " + newsletterCheckbox.isSelected());
			} catch (NoSuchElementException ignore) {
				System.out.println("No checkbox found on this page to demo isSelected().");
			}

			System.out.println("✔ OpenCart Core Locators demo completed successfully.");

		} catch (Exception e) {
			System.out.println("❌ Error: " + e.getMessage());
			e.printStackTrace();
		} finally {
			// 8) Close browser
			driver.quit();
		}
	}
}
