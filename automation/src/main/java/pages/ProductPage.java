package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page object for an individual product detail page.
 * Automates the scenarios in bdd/features/add_product_to_cart.feature
 * (sourced from Manual_Test_Cases.xlsx > "Cart" sheet + related bug reports).
 */
public class ProductPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By quantityField = By.id("input-quantity");
    private final By addToCartButton = By.id("button-cart");
    private final By successAlert = By.cssSelector(".alert-success");
    private final By productTitle = By.cssSelector("#content h1, .product-info h1");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void setQuantity(String quantity) {
        WebElement field = wait.waitForVisible(quantityField);
        field.clear();
        field.sendKeys(quantity);
    }

    public void clickAddToCart() {
        wait.waitForClickable(addToCartButton).click();
    }

    public boolean isAddedToCartConfirmationDisplayed() {
        return !driver.findElements(successAlert).isEmpty();
    }

    public String getProductTitle() {
        return wait.waitForVisible(productTitle).getText().trim();
    }

    /**
     * OpenCart does not expose availability via a simple CSS attribute, and Selenium's
     * CSS engine does not support :contains(). Availability text is read from the full
     * product-info block and searched in Java instead of via a brittle XPath/CSS trick.
     */
    public boolean isMarkedOutOfStock() {
        String pageText = driver.findElement(By.cssSelector("#content, .product-info")).getText();
        return pageText.toLowerCase().contains("out of stock");
    }
}
