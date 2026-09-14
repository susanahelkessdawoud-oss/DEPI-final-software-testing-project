package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page object for the guest/registered checkout flow.
 * Automates the scenarios in bdd/features/checkout.feature
 * (sourced from Manual_Test_Cases.xlsx > "Checkout Process" section).
 */
public class CheckoutPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By guestCheckoutRadio = By.cssSelector("input[value='guest']");
    private final By continueButtons = By.cssSelector("input[value='Continue'], button.btn-primary");
    private final By emailField = By.id("input-email");
    private final By firstNameField = By.id("input-payment-firstname");
    private final By lastNameField = By.id("input-payment-lastname");
    private final By addressField = By.id("input-payment-address-1");
    private final By cityField = By.id("input-payment-city");
    private final By postcodeField = By.id("input-payment-postcode");
    private final By termsCheckbox = By.name("agree");
    private final By confirmOrderButton = By.id("button-confirm");
    private final By orderConfirmationHeading = By.cssSelector("#content h1");
    private final By validationError = By.cssSelector(".text-danger, .alert-danger");
    private final By orderTotalRow = By.cssSelector("#checkout-total tr:last-child td:last-child");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void chooseGuestCheckout() {
        wait.waitForClickable(guestCheckoutRadio).click();
    }

    public void fillGuestDetails(String email, String firstName, String lastName,
                                  String address, String city, String postcode) {
        wait.waitForVisible(emailField).sendKeys(email);
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(postcodeField).sendKeys(postcode);
    }

    public void agreeToTerms() {
        driver.findElement(termsCheckbox).click();
    }

    public void confirmOrder() {
        wait.waitForClickable(confirmOrderButton).click();
    }

    public String getOrderConfirmationText() {
        return wait.waitForVisible(orderConfirmationHeading).getText().trim();
    }

    public boolean isValidationErrorDisplayed() {
        return !driver.findElements(validationError).isEmpty();
    }

    public String getOrderTotalText() {
        return wait.waitForVisible(orderTotalRow).getText().trim();
    }
}
