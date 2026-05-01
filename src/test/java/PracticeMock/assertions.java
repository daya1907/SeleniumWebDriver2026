package PracticeMock;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class assertions {

    WebDriver driver;

    // Locators
    private By username = By.id("username");
    private By password = By.id("password");
    private By loginButton = By.id("submit");
    private By errorMessage = By.id("error");

    // Constructor
    public assertions(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterUsername(String user) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText().trim();
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}