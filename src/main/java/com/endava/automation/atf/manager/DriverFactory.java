package com.endava.automation.atf.manager;

import com.endava.automation.atf.constant.DriverType;
import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Log4j2
public class DriverFactory {

    private static final DriverFactory INSTANCE = new DriverFactory();
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private final DriverType driverType;
    private final boolean headless;
    private final boolean maximizeWindow;
    private final long implicitWaitSeconds;

    private DriverFactory() {
        var cfg = FileReaderManager.getInstance().getConfigFileReader();
        driverType = cfg.getBrowser();
        headless = cfg.getHeadLessMode();
        maximizeWindow = cfg.getWindowMaximize();
        implicitWaitSeconds = cfg.getImplicitlyWait();
    }

    public static DriverFactory getInstance() {
        return INSTANCE;
    }

    public WebDriver getDriver() {
        WebDriver driver = DRIVER.get();

        if (!isAlive(driver)) {
            log.info("Creating new driver for thread: {}", Thread.currentThread().getName());
            DRIVER.remove();

            // Retry driver creation up to 3 times
            int maxRetries = 3;
            int attempt = 0;
            Exception lastException = null;

            while (attempt < maxRetries) {
                try {
                    driver = createDriver();
                    configureDriver(driver);
                    DRIVER.set(driver);
                    log.info("Driver created successfully on attempt {}", attempt + 1);
                    return driver;
                } catch (Exception e) {
                    attempt++;
                    lastException = e;
                    log.warn("Driver creation failed (attempt {}/{}): {}",
                        attempt, maxRetries, e.getMessage());

                    if (attempt < maxRetries) {
                        try {
                            Thread.sleep(2000); // Wait 2 seconds before retry
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }

            // All retries failed
            log.error("Failed to create driver after {} attempts", maxRetries);
            throw new RuntimeException("Could not create WebDriver after " + maxRetries + " attempts", lastException);
        }
        return driver;
    }

    public void quitDriver() {
        WebDriver driver = DRIVER.get();

        if (driver != null) {
            log.info("Quitting driver for thread: {}", Thread.currentThread().getName());
            try {
                driver.quit();
            } catch (Exception e) {
                log.error("Error quitting driver", e);
            }
        } else {
            log.warn("No driver found to quit for thread: {}", Thread.currentThread().getName());
        }
        DRIVER.remove();
    }

    private boolean isAlive(WebDriver driver) {
        if (driver == null) return false;

        try {
            if (driver instanceof RemoteWebDriver rwd)
                return rwd.getSessionId() != null;

            driver.getTitle();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private WebDriver createDriver() {
        return switch (driverType) {
            case CHROME -> createChrome();
            case FIREFOX -> createFirefox();
            default -> throw new IllegalStateException("Unsupported driver: " + driverType);
        };
    }

    private WebDriver createChrome() {
        log.info("Starting ChromeDriver...");
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // Page load strategy
        String strategyStr = FileReaderManager.getInstance()
                .getConfigFileReader()
                .getPageLoadStrategy();
        try {
            PageLoadStrategy strategy = PageLoadStrategy.valueOf(strategyStr);
            options.setPageLoadStrategy(strategy);
            log.info("Using PageLoadStrategy: {}", strategy);
        } catch (IllegalArgumentException e) {
            log.warn("Invalid PageLoadStrategy: {}, using NORMAL", strategyStr);
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        }

        if (headless)
            options.addArguments("--headless=new", "--disable-gpu");

        options.addArguments("--incognito", "--no-sandbox", "--disable-dev-shm-usage", "--disable-notifications");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        return new ChromeDriver(options);
    }

    private WebDriver createFirefox() {
        log.info("Starting FirefoxDriver...");

        try {
            WebDriverManager.firefoxdriver().setup();
        } catch (Exception e) {
            log.error("Failed to setup Firefox driver via WebDriverManager", e);
            throw new RuntimeException("Firefox driver setup failed. Please check Firefox installation.", e);
        }

        FirefoxOptions options = new FirefoxOptions();

        // Page load strategy
        String strategyStr = FileReaderManager.getInstance()
                .getConfigFileReader()
                .getPageLoadStrategy();
        try {
            PageLoadStrategy strategy = PageLoadStrategy.valueOf(strategyStr);
            options.setPageLoadStrategy(strategy);
            log.info("Using PageLoadStrategy: {}", strategy);
        } catch (IllegalArgumentException e) {
            log.warn("Invalid PageLoadStrategy: {}, using NORMAL", strategyStr);
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        }

        // Headless mode with improved options
        if (headless) {
            options.addArguments("--headless");
            options.addArguments("--width=1920");
            options.addArguments("--height=1080");
        }

        // Additional Firefox preferences for stability
        options.setAcceptInsecureCerts(true);
        options.addPreference("dom.webdriver.enabled", false);
        options.addPreference("useAutomationExtension", false);

        log.info("Firefox options configured: headless={}, pageLoadStrategy={}", headless, strategyStr);

        try {
            return new FirefoxDriver(options);
        } catch (Exception e) {
            log.error("Failed to create FirefoxDriver. Error: {}", e.getMessage());
            log.error("Please check: 1) Firefox is installed, 2) GeckoDriver is compatible, 3) Try Chrome instead");
            throw new RuntimeException("Firefox driver creation failed. Consider switching to Chrome in config.properties", e);
        }
    }

    private void configureDriver(WebDriver driver) {
        if (maximizeWindow) {
            try {
                driver.manage().window().maximize();
            } catch (Exception e) {
                log.warn("Could not maximize window", e);
            }
        }

        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ofSeconds(implicitWaitSeconds));
    }
}