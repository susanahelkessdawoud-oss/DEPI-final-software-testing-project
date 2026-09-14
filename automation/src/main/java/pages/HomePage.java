package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page object for the storefront home page: top navigation, search box,
 * and the header account/cart links.
 *
 * NOTE: locators below are best-effort selectors for the LambdaTest
 * E-Commerce Playground (an OpenCart-based demo store) written from the
 * documented OpenCart theme structure. Because this framework was built in
 * a sandboxed environment with no browser access to the live site, locators
 * have NOT been verified against the running DOM. Before first real run,
 * validate each locator against https://ecommerce-playground.lambdatest.io/
 * and adjust as needed - see automation/README.md "Known Limitations".
 */
public class HomePage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By searchBox = By.name("search");
    private final By searchButton = By.cssSelector("button.btn-search, #search button");
    private final By topMenu = By.cssSelector("#top-menu, .navbar-nav");
    private final By accountLink = By.cssSelector("a[title='My Account'], #top-links a.dropdown-toggle");
    private final By loginLinkInDropdown = By.linkText("Login");
    private final By registerLinkInDropdown = By.linkText("Register");
    private final By cartLink = By.cssSelector("#cart, .btn-cart, a[title='Shopping Cart']");
    private final By logo = By.cssSelector(".header-logo, #logo a");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public void searchFor(String keyword) {
        WebElement box = wait.waitForVisible(searchBox);
        box.clear();
        box.sendKeys(keyword);
        wait.waitForClickable(searchButton).click();
    }

    public void openLoginPage() {
        wait.waitForClickable(accountLink).click();
        wait.waitForClickable(loginLinkInDropdown).click();
    }

    public void openRegisterPage() {
        wait.waitForClickable(accountLink).click();
        wait.waitForClickable(registerLinkInDropdown).click();
    }

    public void openCart() {
        wait.waitForClickable(cartLink).click();
    }

    public void clickLogo() {
        wait.waitForClickable(logo).click();
    }

    public boolean isTopMenuDisplayed() {
        return wait.waitForVisible(topMenu).isDisplayed();
    }

    public void clickCategoryByName(String categoryName) {
        By categoryLocator = By.linkText(categoryName);
        wait.waitForClickable(categoryLocator).click();
    }
}
