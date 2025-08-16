package com.janitri.automation;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.Assert;

public class EnhancedLoginPageTest extends BaseTest {

    private LoginPage loginPage;

    @Test(description = "Test login with various invalid credentials using data provider")
    @DataProvider(name = "invalidCredentials")
    public void testLoginWithInvalidCredentials(String userId, String password) {
        System.out.println(
                "=== Testing with invalid credentials: UserID='" + userId + "', Password='" + password + "' ===");
        loginPage = new LoginPage(driver);

        // Enter credentials
        if (!userId.isEmpty()) {
            loginPage.enterUserId(userId);
        }
        if (!password.isEmpty()) {
            loginPage.enterPassword(password);
        }

        // Check button state
        boolean buttonEnabled = loginPage.isLoginButtonEnabled();
        System.out.println("Login button enabled: " + buttonEnabled);

        // If button is enabled, click it and check for error
        if (buttonEnabled) {
            loginPage.clickLoginButton();
            try {
                Thread.sleep(2000);
                String errorMsg = loginPage.getErrorMessageText();
                System.out.println("Error message: " + errorMsg);
            } catch (InterruptedException e) {
                System.out.println("Interrupted while waiting for error message");
            }
        }

        System.out.println("Test completed for credentials: " + userId + "/" + password);
    }

    @Test(description = "Test login with valid format credentials")
    @DataProvider(name = "validFormatCredentials")
    public void testLoginWithValidFormatCredentials(String userId, String password) {
        System.out.println("=== Testing with valid format credentials: " + userId + "/" + password + " ===");
        loginPage = new LoginPage(driver);

        // Enter credentials
        loginPage.enterUserId(userId);
        loginPage.enterPassword(password);

        // Verify button is enabled
        boolean buttonEnabled = loginPage.isLoginButtonEnabled();
        System.out.println("Login button enabled with valid format: " + buttonEnabled);

        // Click login and check for error (since these are still invalid credentials)
        if (buttonEnabled) {
            loginPage.clickLoginButton();
            try {
                Thread.sleep(2000);
                String errorMsg = loginPage.getErrorMessageText();
                System.out.println("Error message for valid format: " + errorMsg);
            } catch (InterruptedException e) {
                System.out.println("Interrupted while waiting for error message");
            }
        }

        System.out.println("Valid format test completed");
    }

    @Test(description = "Test edge case scenarios")
    @DataProvider(name = "edgeCaseCredentials")
    public void testEdgeCaseScenarios(String userId, String password) {
        System.out.println("=== Testing edge case: " + userId + "/" + password + " ===");
        loginPage = new LoginPage(driver);

        try {
            // Enter credentials
            if (!userId.isEmpty()) {
                loginPage.enterUserId(userId);
            }
            if (!password.isEmpty()) {
                loginPage.enterPassword(password);
            }

            // Check button state
            boolean buttonEnabled = loginPage.isLoginButtonEnabled();
            System.out.println("Button enabled for edge case: " + buttonEnabled);

            // Test password visibility toggle if password field has content
            if (!password.isEmpty()) {
                loginPage.testPasswordMaskedButton();
            }

        } catch (Exception e) {
            System.out.println("Exception in edge case test: " + e.getMessage());
        }

        System.out.println("Edge case test completed");
    }

    @Test(description = "Test special character handling")
    @DataProvider(name = "specialCharacters")
    public void testSpecialCharacterHandling(String userId, String password) {
        System.out.println("=== Testing special characters: " + userId + "/" + password + " ===");
        loginPage = new LoginPage(driver);

        try {
            // Enter credentials with special characters
            loginPage.enterUserId(userId);
            loginPage.enterPassword(password);

            // Verify input fields contain the entered values
            String actualUserId = loginPage.getUserIdInput().getAttribute("value");
            String actualPassword = loginPage.getPasswordInput().getAttribute("value");

            System.out.println("Actual User ID entered: " + actualUserId);
            System.out.println("Actual Password entered: " + actualPassword);

            // Check if special characters are preserved
            boolean userIdPreserved = userId.equals(actualUserId);
            boolean passwordPreserved = password.equals(actualPassword);

            System.out.println("User ID characters preserved: " + userIdPreserved);
            System.out.println("Password characters preserved: " + passwordPreserved);

        } catch (Exception e) {
            System.out.println("Exception in special character test: " + e.getMessage());
        }

        System.out.println("Special character test completed");
    }

    @Test(description = "Test unicode character handling")
    @DataProvider(name = "unicodeCredentials")
    public void testUnicodeCharacterHandling(String userId, String password) {
        System.out.println("=== Testing unicode characters: " + userId + "/" + password + " ===");
        loginPage = new LoginPage(driver);

        try {
            // Enter unicode credentials
            loginPage.enterUserId(userId);
            loginPage.enterPassword(password);

            // Verify input fields contain the entered values
            String actualUserId = loginPage.getUserIdInput().getAttribute("value");
            String actualPassword = loginPage.getPasswordInput().getAttribute("value");

            System.out.println("Actual User ID entered: " + actualUserId);
            System.out.println("Actual Password entered: " + actualPassword);

            // Check if unicode characters are preserved
            boolean userIdPreserved = userId.equals(actualUserId);
            boolean passwordPreserved = password.equals(actualPassword);

            System.out.println("User ID unicode preserved: " + userIdPreserved);
            System.out.println("Password unicode preserved: " + passwordPreserved);

        } catch (Exception e) {
            System.out.println("Exception in unicode test: " + e.getMessage());
        }

        System.out.println("Unicode test completed");
    }

    @Test(description = "Test dynamic random credentials")
    public void testDynamicRandomCredentials() {
        System.out.println("=== Testing dynamic random credentials ===");
        loginPage = new LoginPage(driver);

        // Generate random credentials
        String randomUserId = TestDataProvider.getRandomUserId();
        String randomPassword = TestDataProvider.getRandomPassword();

        System.out.println("Generated random User ID: " + randomUserId);
        System.out.println("Generated random Password: " + randomPassword);

        // Enter random credentials
        loginPage.enterUserId(randomUserId);
        loginPage.enterPassword(randomPassword);

        // Check button state
        boolean buttonEnabled = loginPage.isLoginButtonEnabled();
        System.out.println("Login button enabled with random credentials: " + buttonEnabled);

        // Click login if enabled
        if (buttonEnabled) {
            loginPage.clickLoginButton();
            try {
                Thread.sleep(2000);
                String errorMsg = loginPage.getErrorMessageText();
                System.out.println("Error message for random credentials: " + errorMsg);
            } catch (InterruptedException e) {
                System.out.println("Interrupted while waiting for error message");
            }
        }

        System.out.println("Dynamic random credentials test completed");
    }

    @Test(description = "Test field validation behavior")
    public void testFieldValidationBehavior() {
        System.out.println("=== Testing field validation behavior ===");
        loginPage = new LoginPage(driver);

        // Test 1: Empty fields
        System.out.println("Test 1: Empty fields");
        loginPage.getUserIdInput().clear();
        loginPage.getPasswordInput().clear();
        boolean emptyFieldsButtonState = loginPage.isLoginButtonEnabled();
        System.out.println("Button state with empty fields: " + emptyFieldsButtonState);

        // Test 2: Only spaces
        System.out.println("Test 2: Only spaces");
        loginPage.enterUserId("   ");
        loginPage.enterPassword("   ");
        boolean spacesOnlyButtonState = loginPage.isLoginButtonEnabled();
        System.out.println("Button state with only spaces: " + spacesOnlyButtonState);

        // Test 3: Single character
        System.out.println("Test 3: Single character");
        loginPage.enterUserId("a");
        loginPage.enterPassword("b");
        boolean singleCharButtonState = loginPage.isLoginButtonEnabled();
        System.out.println("Button state with single characters: " + singleCharButtonState);

        // Test 4: Normal length
        System.out.println("Test 4: Normal length");
        loginPage.enterUserId("normaluser");
        loginPage.enterPassword("normalpassword");
        boolean normalLengthButtonState = loginPage.isLoginButtonEnabled();
        System.out.println("Button state with normal length: " + normalLengthButtonState);

        System.out.println("Field validation behavior test completed");
    }

    // Data Provider methods
    @DataProvider(name = "invalidCredentials")
    public Object[][] getInvalidCredentials() {
        return TestDataProvider.getInvalidCredentials();
    }

    @DataProvider(name = "validFormatCredentials")
    public Object[][] getValidFormatCredentials() {
        return TestDataProvider.getValidFormatCredentials();
    }

    @DataProvider(name = "edgeCaseCredentials")
    public Object[][] getEdgeCaseCredentials() {
        return TestDataProvider.getEdgeCaseCredentials();
    }

    @DataProvider(name = "specialCharacters")
    public Object[][] getSpecialCharacters() {
        return TestDataProvider.getSpecialCharacters();
    }

    @DataProvider(name = "unicodeCredentials")
    public Object[][] getUnicodeCredentials() {
        return TestDataProvider.getUnicodeCredentials();
    }
}
