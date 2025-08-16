package com.janitri.automation;

import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginPageTest extends BaseTest {
    
    private LoginPage loginPage;
    
    @Test(description = "Validate presence of all page elements")
    public void testPageElementsPresence() {
        System.out.println("=== Testing Page Elements Presence ===");
        loginPage = new LoginPage(driver);
        loginPage.validatePageElements();
        System.out.println("Page elements validation completed");
    }
    
    @Test(description = "Test login button disabled when fields are empty")
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        System.out.println("=== Testing Login Button Disabled When Fields Are Empty ===");
        loginPage = new LoginPage(driver);
        loginPage.testLoginButtonDisabledWhenFieldAreEmpty();
        System.out.println("Login button disabled test completed");
    }
    
    @Test(description = "Test password masking/unmasking toggle functionality")
    public void testPasswordMaskingToggle() {
        System.out.println("=== Testing Password Masking Toggle ===");
        loginPage = new LoginPage(driver);
        loginPage.testPasswordMaskedButton();
        System.out.println("Password masking toggle test completed");
    }
    
    @Test(description = "Test invalid login shows error message")
    public void testInvalidLoginShowsError() {
        System.out.println("=== Testing Invalid Login Error Message ===");
        loginPage = new LoginPage(driver);
        loginPage.testInvalidLoginShowErrorMsg();
        System.out.println("Invalid login error message test completed");
    }
    
    @Test(description = "Test complete login flow with invalid credentials")
    public void testCompleteLoginFlow() {
        System.out.println("=== Testing Complete Login Flow ===");
        loginPage = new LoginPage(driver);
        
        // Test 1: Validate page elements
        System.out.println("Step 1: Validating page elements...");
        loginPage.validatePageElements();
        
        // Test 2: Test with empty fields
        System.out.println("Step 2: Testing with empty fields...");
        loginPage.testLoginButtonDisabledWhenFieldAreEmpty();
        
        // Test 3: Test password visibility toggle
        System.out.println("Step 3: Testing password visibility toggle...");
        loginPage.testPasswordMaskedButton();
        
        // Test 4: Test with invalid credentials
        System.out.println("Step 4: Testing with invalid credentials...");
        loginPage.testInvalidLoginShowErrorMsg();
        
        System.out.println("Complete login flow test completed");
    }
    
    @Test(description = "Test UI behavior with different input combinations")
    public void testUIBehaviorWithDifferentInputs() {
        System.out.println("=== Testing UI Behavior with Different Inputs ===");
        loginPage = new LoginPage(driver);
        
        // Test with only user ID
        System.out.println("Testing with only User ID...");
        loginPage.enterUserId("test_user");
        loginPage.getPasswordInput().clear();
        boolean buttonStateWithOnlyUserId = loginPage.isLoginButtonEnabled();
        System.out.println("Login button enabled with only User ID: " + buttonStateWithOnlyUserId);
        
        // Test with only password
        System.out.println("Testing with only Password...");
        loginPage.getUserIdInput().clear();
        loginPage.enterPassword("test_password");
        boolean buttonStateWithOnlyPassword = loginPage.isLoginButtonEnabled();
        System.out.println("Login button enabled with only Password: " + buttonStateWithOnlyPassword);
        
        // Test with both fields filled
        System.out.println("Testing with both fields filled...");
        loginPage.enterUserId("test_user");
        loginPage.enterPassword("test_password");
        boolean buttonStateWithBothFields = loginPage.isLoginButtonEnabled();
        System.out.println("Login button enabled with both fields: " + buttonStateWithBothFields);
        
        System.out.println("UI behavior test completed");
    }
}
