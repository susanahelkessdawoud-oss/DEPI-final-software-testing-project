package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;

/**
 * Automates the scenarios in bdd/features/product_search.feature, which map
 * to Manual_Test_Cases.xlsx > "homepage" sheet (search-related cases).
 */
public class SearchTests extends BaseTest {

    @Test(description = "Search returns matching results for a valid keyword")
    public void searchWithValidKeyword_shouldReturnResults() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.searchFor("Mac");

        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.hasResults(),
                "Expected at least one product result for the keyword 'Mac'.");
    }

    @Test(description = "Search returns no results for a keyword with no matches")
    public void searchWithNoMatchingKeyword_shouldShowNoResultsMessage() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.searchFor("zzz_no_such_product_zzz");

        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertFalse(results.hasResults(),
                "Expected zero product results for a nonsense keyword.");
    }

    @Test(description = "Search is case-insensitive")
    public void searchIsCaseInsensitive() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.searchFor("MacBook");
        SearchResultsPage upperResults = new SearchResultsPage(driver);
        int upperCount = upperResults.getResultCount();

        navigateToBaseUrl();
        home.searchFor("macbook");
        SearchResultsPage lowerResults = new SearchResultsPage(driver);
        int lowerCount = lowerResults.getResultCount();

        Assert.assertEquals(lowerCount, upperCount,
                "Expected the same result count regardless of search term casing.");
    }
}
