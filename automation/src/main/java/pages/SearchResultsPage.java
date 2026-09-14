package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

/**
 * Page object for the product search results / listing page.
 * Automates the scenarios in bdd/features/product_search.feature.
 */
public class SearchResultsPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By productCards = By.cssSelector(".product-thumb, .product-layout");
    private final By noResultsMessage = By.cssSelector("#content p");
    private final By categoryFilterLinks = By.cssSelector(".category-filter a, .refine-search a");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public int getResultCount() {
        return driver.findElements(productCards).size();
    }

    public boolean hasResults() {
        return getResultCount() > 0;
    }

    public String getNoResultsText() {
        return wait.waitForVisible(noResultsMessage).getText().trim();
    }

    public List<WebElement> getProductCards() {
        return driver.findElements(productCards);
    }

    public void filterByCategory(String categoryName) {
        wait.waitForClickable(By.linkText(categoryName)).click();
    }
}
