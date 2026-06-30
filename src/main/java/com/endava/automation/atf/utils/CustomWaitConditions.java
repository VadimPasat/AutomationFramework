package com.endava.automation.atf.utils;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;


//Custom wait conditions for complex scenarios that built-in ExpectedConditions don't cover.

@Log4j2
public final class CustomWaitConditions {

    private CustomWaitConditions() {
    }

    // Wait for jQuery AJAX calls to complete
    public static ExpectedCondition<Boolean> jQueryAjaxComplete() {
        return driver -> {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                Object result = js.executeScript("return typeof jQuery !== 'undefined' && jQuery.active === 0");
                return Boolean.TRUE.equals(result);
            } catch (Exception e) {
                log.debug("jQuery not available or error checking AJAX status", e);
                return true; // If jQuery not present, assume no AJAX
            }
        };
    }

    //Wait for Angular (AngularJS) to be ready
    public static ExpectedCondition<Boolean> angularReady() {
        return driver -> {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                Object result = js.executeScript(
                        "return window.angular === undefined || " +
                                "angular.element(document).injector().get('$http').pendingRequests.length === 0"
                );
                return Boolean.TRUE.equals(result);
            } catch (Exception e) {
                log.debug("Angular not available or error checking status", e);
                return true; // If Angular not present, assume ready
            }
        };
    }

    // Wait for document ready state to be complete
    public static ExpectedCondition<Boolean> documentReady() {
        return driver -> {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                Object result = js.executeScript("return document.readyState");
                return "complete".equals(result);
            } catch (Exception e) {
                log.error("Error checking document ready state", e);
                return false;
            }
        };
    }

    // Wait for element to stop moving (useful for animations)
    public static ExpectedCondition<Boolean> elementStopsMoving(WebElement element) {
        return new ExpectedCondition<Boolean>() {
            private Integer lastY = null;

            @Override
            public Boolean apply(WebDriver driver) {
                try {
                    int currentY = element.getLocation().getY();
                    if (lastY != null && lastY.equals(currentY)) {
                        return true;
                    }
                    lastY = currentY;
                    return false;
                } catch (Exception e) {
                    log.debug("Element position check failed", e);
                    return false;
                }
            }

            @Override
            public String toString() {
                return "element to stop moving";
            }
        };
    }

    //Wait for page load to complete (combination of document ready + no pending requests)
    public static ExpectedCondition<Boolean> pageFullyLoaded() {
        return driver -> {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;

                // Check document ready
                Object readyState = js.executeScript("return document.readyState");
                if (!"complete".equals(readyState)) {
                    return false;
                }

                // Check jQuery if available
                try {
                    Object jQueryActive = js.executeScript("return typeof jQuery !== 'undefined' ? jQuery.active : 0");
                    if (jQueryActive instanceof Long && ((Long) jQueryActive) > 0) {
                        return false;
                    }
                } catch (Exception ignored) {
                    // jQuery not present, skip
                }

                return true;
            } catch (Exception e) {
                log.error("Error checking page load status", e);
                return false;
            }
        };
    }

    //Wait for specific text to appear in page source
    public static ExpectedCondition<Boolean> textInPageSource(String text) {
        return driver -> {
            try {
                return driver.getPageSource().contains(text);
            } catch (Exception e) {
                log.error("Error checking page source", e);
                return false;
            }
        };
    }

    // Wait for number of windows to be a specific count
    public static ExpectedCondition<Boolean> numberOfWindowsToBe(int expectedCount) {
        return driver -> {
            try {
                return driver.getWindowHandles().size() == expectedCount;
            } catch (Exception e) {
                log.error("Error counting windows", e);
                return false;
            }
        };
    }
}

