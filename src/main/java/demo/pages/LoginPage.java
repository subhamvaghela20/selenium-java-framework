package demo.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private By email = By.name("email");
    private By password = By.name("password");
    private By loginBtn = By.xpath("//button[text()='Login']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void enterEmail(String userEmail) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(email)
        ).sendKeys(userEmail);
    }

    public void enterPassword(String pwd) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(password)
        ).sendKeys(pwd);
    }

    public void clickLogin() {
        wait.until(
            ExpectedConditions.elementToBeClickable(loginBtn)
        ).click();
    }

    // Combined Login Method
    public void login(String userEmail, String pwd) {
        enterEmail(userEmail);
        enterPassword(pwd);
        clickLogin();
    }
}