package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page object for the account login page.
 * Automates the scenarios in bdd/features/login.feature
 * (sourced from Manual_Test_Cases.xlsx > "login" sheet, TC_01-TC_09).
 */
public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By emailField = By.id("input-email");
    private final By passwordField = By.id("input-password");
    private final By loginButton = By.cssSelector("input[value='Login'], button[type='submit']");
    private final By alertDanger = By.cssSelector(".alert-danger");
    private final By forgottenPasswordLink = By.linkText("Forgotten Password");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void enterEmail(String email) {
        WebElement field = wait.waitForVisible(emailField);
        field.clear();
        field.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement field = wait.waitForVisible(passwordField);
        field.clear();
        field.sendKeys(password);
    }

    public void clickLogin() {
        wait.waitForClickable(loginButton).click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.waitForVisible(alertDanger).getText().trim();
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(alertDanger).isEmpty();
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("route=account/login");
    }
}
