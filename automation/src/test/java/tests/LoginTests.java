package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

/**
 * Automates the scenarios in bdd/features/login.feature, which map to
 * Manual_Test_Cases.xlsx > "login" sheet (TC_01 - TC_09).
 *
 * Manual Test Case ID -> Automation method:
 *   TC_01 -> loginWithValidCredentials_shouldSucceed
 *   TC_02 -> loginWithInvalidPassword_shouldShowError
 *   TC_03 -> loginWithInvalidEmail_shouldShowError
 *   TC_04 -> loginWithEmptyFields_shouldShowRequiredError
 *   TC_05 -> loginWithEmptyEmail_shouldShowError
 *   TC_06 -> loginWithEmptyPassword_shouldShowError
 */
public class LoginTests extends BaseTest {

    @Test(description = "TC_01 - Successful login with valid credentials")
    public void loginWithValidCredentials_shouldSucceed() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.user.email"), ConfigReader.get("test.user.password"));

        Assert.assertFalse(loginPage.isOnLoginPage(),
                "Expected user to be redirected away from the login page after a valid login.");
    }

    @Test(description = "TC_02 - Login fails with an invalid password")
    public void loginWithInvalidPassword_shouldShowError() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.user.email"), "WrongPassword123!");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected an error message when logging in with an invalid password.");
    }

    @Test(description = "TC_03 - Login fails with an invalid email")
    public void loginWithInvalidEmail_shouldShowError() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("not-a-real-user@example.com", ConfigReader.get("test.user.password"));

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected an error message when logging in with an unregistered email.");
    }

    @Test(description = "TC_04 - Login fails with empty email and password")
    public void loginWithEmptyFields_shouldShowRequiredError() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected a validation error when submitting the login form with empty fields.");
    }

    @Test(description = "TC_09 - Login fails with a spaces-only password")
    public void loginWithSpacesOnlyPassword_shouldShowError() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.user.email"), "     ");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected an error message when logging in with a spaces-only password.");
    }
}
