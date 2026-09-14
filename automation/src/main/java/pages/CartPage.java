package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

/**
 * Page object for the shopping cart page.
 * Automates the scenarios in bdd/features/cart_management.feature
 * (sourced from Manual_Test_Cases.xlsx > "Cart" sheet + related bug reports,
 * e.g. "Update Quantity to Zero in Cart").
 */
public class CartPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By cartRows = By.cssSelector("table.table tbody tr");
    private final By quantityInputs = By.cssSelector("input[name^='quantity']");
    private final By updateButtons = By.cssSelector("button[data-original-title='Update'], button.btn-primary");
    private final By removeButtons = By.cssSelector("button[data-original-title='Remove'], button.btn-danger");
    private final By subtotalCell = By.cssSelector("tr:last-child td:last-child, .table-responsive .text-right");
    private final By couponCodeField = By.id("input-coupon");
    private final By applyCouponButton = By.id("button-coupon");
    private final By couponAlert = By.cssSelector(".alert");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public int getItemCount() {
        return driver.findElements(cartRows).size();
    }

    public void updateQuantity(int rowIndex, String newQuantity) {
        List<WebElement> inputs = driver.findElements(quantityInputs);
        WebElement field = inputs.get(rowIndex);
        field.clear();
        field.sendKeys(newQuantity);
        driver.findElements(updateButtons).get(rowIndex).click();
    }

    public void removeItem(int rowIndex) {
        driver.findElements(removeButtons).get(rowIndex).click();
    }

    public String getSubtotalText() {
        return wait.waitForVisible(subtotalCell).getText().trim();
    }

    public void applyCoupon(String code) {
        wait.waitForVisible(couponCodeField).sendKeys(code);
        driver.findElement(applyCouponButton).click();
    }

    public String getCouponMessage() {
        return wait.waitForVisible(couponAlert).getText().trim();
    }

    public boolean isEmpty() {
        return getItemCount() == 0;
    }
}
