package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page object for the account registration page.
 * Automates the scenarios in bdd/features/registration.feature
 * (sourced from Manual_Test_Cases.xlsx > "Register" sheet).
 */
public class RegistrationPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By firstNameField = By.id("input-firstname");
    private final By lastNameField = By.id("input-lastname");
    private final By emailField = By.id("input-email");
    private final By passwordField = By.id("input-password");
    private final By confirmPasswordField = By.id("input-confirm");
    private final By privacyPolicyCheckbox = By.name("agree");
    private final By continueButton = By.cssSelector("input[value='Continue'], button[type='submit']");
    private final By alertDanger = By.cssSelector(".alert-danger");
    private final By successHeading = By.cssSelector("#content h1");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void fillRegistrationForm(String firstName, String lastName, String email,
                                      String password, String confirmPassword) {
        wait.waitForVisible(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void agreeToPrivacyPolicy() {
        driver.findElement(privacyPolicyCheckbox).click();
    }

    public void submit() {
        wait.waitForClickable(continueButton).click();
    }

    public String getErrorMessage() {
        return wait.waitForVisible(alertDanger).getText().trim();
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(alertDanger).isEmpty();
    }

    public String getSuccessHeadingText() {
        return wait.waitForVisible(successHeading).getText().trim();
    }
}
