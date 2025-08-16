package com.janitri.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Locators
    private By userIdInput = By.id("userId");
    private By passwordInput = By.id("password");
    private By loginButton = By.xpath("//button[contains(text(), 'Login') or contains(@class, 'login')]");
    private By passwordVisibilityToggle = By.xpath("//button[contains(@class, 'password-toggle') or contains(@aria-label, 'password')]");
    private By pageTitle = By.tagName("h1");
    private By errorMessage = By.xpath("//div[contains(@class, 'error') or contains(@class, 'alert')]");
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    // Getter methods for elements
    public WebElement getUserIdInput() {
        return wait.until(ExpectedConditions.elementToBeClickable(userIdInput));
    }
    
    public WebElement getPasswordInput() {
        return wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
    }
    
    public WebElement getLoginButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(loginButton));
    }
    
    public WebElement getPasswordVisibilityToggle() {
        return wait.until(ExpectedConditions.elementToBeClickable(passwordVisibilityToggle));
    }
    
    public WebElement getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }
    
    public WebElement getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
    }
    
    // Action methods
    public void enterUserId(String userId) {
        getUserIdInput().clear();
        getUserIdInput().sendKeys(userId);
    }
    
    public void enterPassword(String password) {
        getPasswordInput().clear();
        getPasswordInput().sendKeys(password);
    }
    
    public void clickLoginButton() {
        getLoginButton().click();
    }
    
    public void togglePasswordVisibility() {
        getPasswordVisibilityToggle().click();
    }
    
    public String getPasswordInputType() {
        return getPasswordInput().getAttribute("type");
    }
    
    public boolean isLoginButtonEnabled() {
        return getLoginButton().isEnabled();
    }
    
    public String getErrorMessageText() {
        try {
            return getErrorMessage().getText();
        } catch (Exception e) {
            return "No error message found";
        }
    }
    
    // Test methods as specified in assignment
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        // Clear both fields
        getUserIdInput().clear();
        getPasswordInput().clear();
        
        // Verify login button is disabled
        boolean isButtonEnabled = isLoginButtonEnabled();
        System.out.println("Login button enabled state when fields are empty: " + isButtonEnabled);
        
        if (isButtonEnabled) {
            System.out.println("WARNING: Login button should be disabled when fields are empty");
        } else {
            System.out.println("SUCCESS: Login button is correctly disabled when fields are empty");
        }
    }
    
    public void testPasswordMaskedButton() {
        // Check initial password type (should be "password")
        String initialType = getPasswordInputType();
        System.out.println("Initial password input type: " + initialType);
        
        // Click password visibility toggle
        togglePasswordVisibility();
        
        // Check password type after toggle
        String afterToggleType = getPasswordInputType();
        System.out.println("Password input type after toggle: " + afterToggleType);
        
        // Verify password masking/unmasking works
        if (!initialType.equals(afterToggleType)) {
            System.out.println("SUCCESS: Password visibility toggle is working");
        } else {
            System.out.println("WARNING: Password visibility toggle may not be working properly");
        }
    }
    
    public void testInvalidLoginShowErrorMsg() {
        // Enter random invalid credentials
        enterUserId("invalid_user_" + System.currentTimeMillis());
        enterPassword("invalid_password_" + System.currentTimeMillis());
        
        // Click login button
        clickLoginButton();
        
        // Wait for error message and capture it
        try {
            Thread.sleep(2000); // Wait for error message to appear
            String errorMsg = getErrorMessageText();
            System.out.println("Error message displayed: " + errorMsg);
            
            if (!errorMsg.equals("No error message found")) {
                System.out.println("SUCCESS: Error message is displayed for invalid login");
            } else {
                System.out.println("WARNING: No error message found for invalid login");
            }
        } catch (InterruptedException e) {
            System.out.println("Error while waiting for error message: " + e.getMessage());
        }
    }
    
    // Method to validate presence of page elements
    public void validatePageElements() {
        try {
            // Check if page title is present
            WebElement title = getPageTitle();
            System.out.println("Page title found: " + title.getText());
            
            // Check if user ID input is present
            WebElement userIdField = getUserIdInput();
            System.out.println("User ID input field is present: " + userIdField.isDisplayed());
            
            // Check if password input is present
            WebElement passwordField = getPasswordInput();
            System.out.println("Password input field is present: " + passwordField.isDisplayed());
            
            // Check if login button is present
            WebElement loginBtn = getLoginButton();
            System.out.println("Login button is present: " + loginBtn.isDisplayed());
            
            // Check if password visibility toggle is present
            try {
                WebElement toggleBtn = getPasswordVisibilityToggle();
                System.out.println("Password visibility toggle is present: " + toggleBtn.isDisplayed());
            } catch (Exception e) {
                System.out.println("Password visibility toggle not found: " + e.getMessage());
            }
            
            System.out.println("SUCCESS: All required page elements are present");
            
        } catch (Exception e) {
            System.out.println("ERROR: Some page elements are missing: " + e.getMessage());
        }
    }
}
