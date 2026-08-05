package com.endava.automation.atf.hook;

import com.endava.automation.atf.context.ScenarioContext;
import com.endava.automation.atf.manager.DriverFactory;
import com.endava.automation.atf.screenshot.ScreenShot;
import com.endava.automation.atf.screenshot.ScreenshotType;
import com.endava.automation.atf.utils.AllureHistoryManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.nio.file.Path;

@Log4j2
public class AfterHook {

    private static final String DRIVER_KEY = "driver";
    private static final String SCREENSHOT_FOLDER_KEY = "screenshotFolder";

    @After(order = 1)
    public void attachScreenshotOnFailure(Scenario scenario) {

        ScenarioContext ctx = ScenarioContext.get();
        WebDriver driver = ctx.get(DRIVER_KEY, WebDriver.class);

        if (driver == null) return;

        try {
            if (scenario.isFailed()) {
                // Get scenario folder
                String folderName = ctx.get(SCREENSHOT_FOLDER_KEY, String.class);

                if (folderName != null) {
                    // Save full page screenshot to scenario folder
                    Path screenshotPath = ScreenShot.makeScreenShot(
                        ScreenshotType.FULL_PAGE,
                        driver,
                        folderName,
                        "FAILURE_" + scenario.getName(),
                        null
                    );
                    log.info("Failure screenshot saved to: {}", screenshotPath);
                }

                // Also attach to Allure for immediate viewing
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                Allure.addAttachment(
                        "Failure Screenshot - " + scenario.getName(),
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                );
            }
        } catch (Exception e) {
            log.error("Error attaching screenshot", e);
        }
    }

    @After(order = 0)
    public void tearDown() {
        try {
            DriverFactory.getInstance().quitDriver();
        } catch (Exception e) {
            log.error("Error quitting driver", e);
        } finally {
            ScenarioContext.get().clearData();
            ScenarioContext.clear();
            log.info("ScenarioContext cleared");
        }
    }

    @AfterAll
    public static void persistHistory() {
        AllureHistoryManager.saveHistory();
        log.info("Allure history saved");
    }
}