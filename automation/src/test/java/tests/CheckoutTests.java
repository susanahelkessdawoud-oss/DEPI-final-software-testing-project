package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

/**
 * Automates the scenarios in bdd/features/checkout.feature, which map to
 * Manual_Test_Cases.xlsx > "Checkout Process" section
 * (e.g. "Guest Checkout with Valid Data").
 */
public class CheckoutTests extends BaseTest {

    @Test(description = "Successful guest checkout with valid data")
    public void guestCheckoutWithValidData_shouldPlaceOrder() {
        navigateToBaseUrl();

        HomePage home = new HomePage(driver);
        home.searchFor("MacBook");
        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.hasResults(), "Precondition failed: no products found to check out with.");
        results.getProductCards().get(0).click();

        ProductPage product = new ProductPage(driver);
        product.setQuantity("1");
        product.clickAddToCart();

        driver.get(config.ConfigReader.baseUrl() + "index.php?route=checkout/checkout");

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.chooseGuestCheckout();
        checkout.fillGuestDetails(
                "qa.checkout.test@example.com",
                "QA", "Tester",
                "123 Test Street", "Testville", "12345");
        checkout.agreeToTerms();
        checkout.confirmOrder();

        Assert.assertTrue(checkout.getOrderConfirmationText().toLowerCase().contains("order"),
                "Expected an order confirmation heading after completing guest checkout.");
    }

    @Test(description = "Checkout fails when required billing details are missing")
    public void checkoutWithMissingBillingDetails_shouldShowValidationError() {
        navigateToBaseUrl();

        HomePage home = new HomePage(driver);
        home.searchFor("MacBook");
        SearchResultsPage results = new SearchResultsPage(driver);
        results.getProductCards().get(0).click();

        ProductPage product = new ProductPage(driver);
        product.setQuantity("1");
        product.clickAddToCart();

        driver.get(config.ConfigReader.baseUrl() + "index.php?route=checkout/checkout");

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.chooseGuestCheckout();
        // Intentionally leave address fields empty to trigger validation
        checkout.agreeToTerms();
        checkout.confirmOrder();

        Assert.assertTrue(checkout.isValidationErrorDisplayed(),
                "Expected a validation error when required billing fields are left empty.");
    }
}
