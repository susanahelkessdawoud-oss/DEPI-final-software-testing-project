package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

/**
 * Automates the scenarios in bdd/features/add_product_to_cart.feature and
 * bdd/features/cart_management.feature, which map to
 * Manual_Test_Cases.xlsx > "Cart" sheet and the related logged bugs:
 *   - "Add Out of Stock Product to Cart"
 *   - "Update Quantity to Zero in Cart"
 */
public class CartTests extends BaseTest {

    @Test(description = "Successfully add an in-stock product to the cart")
    public void addInStockProduct_shouldSucceed() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.searchFor("MacBook");

        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.hasResults(), "Precondition failed: no products found to add to cart.");
        results.getProductCards().get(0).click();

        ProductPage product = new ProductPage(driver);
        product.setQuantity("1");
        product.clickAddToCart();

        Assert.assertTrue(product.isAddedToCartConfirmationDisplayed(),
                "Expected a confirmation message after adding an in-stock product to the cart.");
    }

    @Test(description = "Regression check for logged bug: adding an out-of-stock product to the cart")
    public void addOutOfStockProduct_shouldBeBlocked() {
        // NOTE: this test encodes the EXPECTED behavior from the Test Plan.
        // The team's manual bug report states the actual current behavior is that the
        // item IS added despite being out of stock - this automated check is expected
        // to FAIL until that defect is fixed, and that failure is the correct signal.
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.searchFor("Nikon");

        SearchResultsPage results = new SearchResultsPage(driver);
        if (!results.hasResults()) {
            throw new org.testng.SkipException("Out-of-stock test product ('Nikon D300') not found in this store instance.");
        }
        results.getProductCards().get(0).click();

        ProductPage product = new ProductPage(driver);
        boolean outOfStock = product.isMarkedOutOfStock();
        if (!outOfStock) {
            throw new org.testng.SkipException("Product is currently in stock; cannot verify out-of-stock behavior.");
        }

        product.clickAddToCart();
        Assert.assertFalse(product.isAddedToCartConfirmationDisplayed(),
                "Defect check: an out-of-stock product should NOT be addable to the cart.");
    }

    @Test(description = "Regression check for logged bug: updating cart quantity to zero should remove the item")
    public void updateCartQuantityToZero_shouldRemoveItem() {
        // NOTE: mirrors the manual bug "Update Quantity to Zero in Cart".
        // Expected to FAIL until the underlying application defect is fixed.
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.searchFor("MacBook");
        SearchResultsPage results = new SearchResultsPage(driver);
        results.getProductCards().get(0).click();

        ProductPage product = new ProductPage(driver);
        product.setQuantity("1");
        product.clickAddToCart();

        home.openCart();
        CartPage cart = new CartPage(driver);
        int countBefore = cart.getItemCount();
        Assert.assertTrue(countBefore > 0, "Precondition failed: cart should contain at least one item.");

        cart.updateQuantity(0, "0");

        Assert.assertTrue(cart.isEmpty(),
                "Expected the item to be removed from the cart when its quantity is updated to zero.");
    }
}
