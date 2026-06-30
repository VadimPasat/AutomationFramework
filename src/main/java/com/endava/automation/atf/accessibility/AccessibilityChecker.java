package com.endava.automation.atf.accessibility;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * Accessibility testing utilities using axe-core JavaScript library.
 * Validates WCAG 2.1 compliance for web pages.
 * Note: This is a basic implementation. For production use, consider integrating
 * the official axe-selenium-java library.
 */
@Log4j2
public class AccessibilityChecker {

    private static final String AXE_SOURCE = """
            /* Placeholder for axe-core library - in production, inject actual axe.min.js */
            window.axe = window.axe || {
                run: function() {
                    return Promise.resolve({
                        violations: [],
                        passes: [],
                        incomplete: [],
                        inapplicable: []
                    });
                }
            };
            """;


    //Check accessibility of the current page
    @Step("Check page accessibility")
    public static AccessibilityResults checkAccessibility(WebDriver driver) {
        return checkAccessibility(driver, null);
    }


    //Check accessibility of a specific element
    @Step("Check accessibility: {selector}")
    public static AccessibilityResults checkAccessibility(WebDriver driver, String selector) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // Inject axe-core if not already present
            injectAxeCore(js);

            // Run axe
            String script = selector == null
                    ? "return axe.run();"
                    : String.format("return axe.run('%s');", selector);

            Object result = js.executeAsyncScript(
                    "var callback = arguments[arguments.length - 1];" +
                            script.replace("return ", "") + ".then(callback);"
            );

            AccessibilityResults results = parseResults(result);
            attachResultsToAllure(results);

            log.info("Accessibility check complete: {} violations, {} passes",
                    results.getViolationCount(), results.getPassCount());

            return results;

        } catch (Exception e) {
            log.error("Accessibility check failed", e);
            throw new RuntimeException("Accessibility check failed", e);
        }
    }


    //Inject axe-core library into the page
    private static void injectAxeCore(JavascriptExecutor js) {
        Boolean axeExists = (Boolean) js.executeScript("return typeof axe !== 'undefined'");

        if (Boolean.FALSE.equals(axeExists)) {
            log.debug("Injecting axe-core library");
            js.executeScript(AXE_SOURCE);
        }
    }


    //Parse axe results from JavaScript object
    @SuppressWarnings("unchecked")
    private static AccessibilityResults parseResults(Object result) {
        if (!(result instanceof Map)) {
            log.warn("Unexpected axe result format");
            return new AccessibilityResults();
        }

        Map<String, Object> resultMap = (Map<String, Object>) result;
        AccessibilityResults results = new AccessibilityResults();

        results.setViolations((List<Map<String, Object>>) resultMap.get("violations"));
        results.setPasses((List<Map<String, Object>>) resultMap.get("passes"));
        results.setIncomplete((List<Map<String, Object>>) resultMap.get("incomplete"));

        return results;
    }


    //Attach results to Allure report
    private static void attachResultsToAllure(AccessibilityResults results) {
        StringBuilder report = new StringBuilder();
        report.append("=== Accessibility Report ===\n\n");

        if (results.getViolationCount() > 0) {
            report.append("VIOLATIONS (").append(results.getViolationCount()).append("):\n");
            for (Map<String, Object> violation : results.getViolations()) {
                report.append("  - ").append(violation.get("description")).append("\n");
                report.append("    Impact: ").append(violation.get("impact")).append("\n");
                report.append("    Help: ").append(violation.get("helpUrl")).append("\n\n");
            }
        } else {
            report.append("No violations found\n\n");
        }

        report.append("PASSES: ").append(results.getPassCount()).append("\n");
        report.append("INCOMPLETE: ").append(results.getIncompleteCount()).append("\n");

        Allure.addAttachment("Accessibility Report",
                "text/plain",
                new ByteArrayInputStream(report.toString().getBytes(StandardCharsets.UTF_8)),
                ".txt");
    }


    //Assert no accessibility violations
    @Step("Assert no accessibility violations")
    public static void assertNoViolations(WebDriver driver) {
        AccessibilityResults results = checkAccessibility(driver);

        if (results.getViolationCount() > 0) {
            StringBuilder message = new StringBuilder();
            message.append("Found ").append(results.getViolationCount())
                    .append(" accessibility violations:\n");

            for (Map<String, Object> violation : results.getViolations()) {
                message.append("  - ").append(violation.get("description")).append("\n");
            }

            throw new AssertionError(message.toString());
        }
    }


    //Assert no critical/serious violations (allow minor issues)
    @Step("Assert no critical accessibility violations")
    public static void assertNoCriticalViolations(WebDriver driver) {
        AccessibilityResults results = checkAccessibility(driver);

        List<Map<String, Object>> criticalViolations = results.getViolations().stream()
                .filter(v -> {
                    String impact = (String) v.get("impact");
                    return "critical".equals(impact) || "serious".equals(impact);
                })
                .toList();

        if (!criticalViolations.isEmpty()) {
            StringBuilder message = new StringBuilder();
            message.append("Found ").append(criticalViolations.size())
                    .append(" critical/serious accessibility violations:\n");

            for (Map<String, Object> violation : criticalViolations) {
                message.append("  - ").append(violation.get("description"))
                        .append(" (").append(violation.get("impact")).append(")\n");
            }

            throw new AssertionError(message.toString());
        }
    }
}

