package com.janitri.automation;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SeleniumUtils {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    public SeleniumUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Wait for element to be clickable
     */
    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Wait for element to be visible
     */
    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Wait for element to be present in DOM
     */
    public WebElement waitForElementPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Check if element is displayed
     */
    public boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }
    
    /**
     * Check if element is enabled
     */
    public boolean isElementEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }
    
    /**
     * Get element text safely
     */
    public String getElementText(By locator) {
        try {
            return driver.findElement(locator).getText();
        } catch (NoSuchElementException | TimeoutException e) {
            return "Element not found";
        }
    }
    
    /**
     * Get element attribute safely
     */
    public String getElementAttribute(By locator, String attribute) {
        try {
            return driver.findElement(locator).getAttribute(attribute);
        } catch (NoSuchElementException | TimeoutException e) {
            return "Attribute not found";
        }
    }
    
    /**
     * Clear and type text into element
     */
    public void clearAndType(By locator, String text) {
        WebElement element = waitForElementClickable(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    /**
     * Click element with retry
     */
    public void clickWithRetry(By locator, int maxRetries) {
        for (int i = 0; i < maxRetries; i++) {
            try {
                WebElement element = waitForElementClickable(locator);
                element.click();
                return;
            } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
                if (i == maxRetries - 1) {
                    throw e;
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
    
    /**
     * Take screenshot (placeholder for future implementation)
     */
    public void takeScreenshot(String fileName) {
        // TODO: Implement screenshot functionality
        System.out.println("Screenshot would be saved as: " + fileName);
    }
    
    /**
     * Wait for page to load completely
     */
    public void waitForPageLoad() {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }
    
    /**
     * Scroll to element
     */
    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    /**
     * Check if alert is present
     */
    public boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }
    
    /**
     * Accept alert if present
     */
    public void acceptAlertIfPresent() {
        if (isAlertPresent()) {
            driver.switchTo().alert().accept();
        }
    }
    
    /**
     * Dismiss alert if present
     */
    public void dismissAlertIfPresent() {
        if (isAlertPresent()) {
            driver.switchTo().alert().dismiss();
        }
    }
}
