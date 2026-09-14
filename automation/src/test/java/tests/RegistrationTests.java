package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegistrationPage;

import java.util.UUID;

/**
 * Automates the scenarios in bdd/features/registration.feature, which map to
 * Manual_Test_Cases.xlsx > "Register" sheet.
 */
public class RegistrationTests extends BaseTest {

    @Test(description = "Successful registration with valid, unique details")
    public void registerWithValidDetails_shouldSucceed() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openRegisterPage();

        String uniqueEmail = "qa.auto." + UUID.randomUUID().toString().substring(0, 8) + "@example.com";

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.fillRegistrationForm("QA", "Automation", uniqueEmail, "StrongPass123!", "StrongPass123!");
        registrationPage.agreeToPrivacyPolicy();
        registrationPage.submit();

        Assert.assertTrue(registrationPage.getSuccessHeadingText().toLowerCase().contains("account"),
                "Expected a success heading confirming account creation.");
    }

    @Test(description = "Registration fails when password confirmation does not match")
    public void registerWithMismatchedPasswords_shouldShowError() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openRegisterPage();

        String uniqueEmail = "qa.auto." + UUID.randomUUID().toString().substring(0, 8) + "@example.com";

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.fillRegistrationForm("QA", "Automation", uniqueEmail, "StrongPass123!", "DifferentPass456!");
        registrationPage.agreeToPrivacyPolicy();
        registrationPage.submit();

        Assert.assertTrue(registrationPage.isErrorDisplayed(),
                "Expected an error message when password confirmation does not match.");
    }

    @Test(description = "Registration fails with a required field left empty")
    public void registerWithMissingRequiredField_shouldShowError() {
        navigateToBaseUrl();
        HomePage home = new HomePage(driver);
        home.openRegisterPage();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.fillRegistrationForm("", "Automation", "qa.auto@example.com", "StrongPass123!", "StrongPass123!");
        registrationPage.agreeToPrivacyPolicy();
        registrationPage.submit();

        Assert.assertTrue(registrationPage.isErrorDisplayed(),
                "Expected a validation error when a required field (first name) is left empty.");
    }
}
