package com.endava.automation.atf.page;

import com.endava.automation.atf.context.ScenarioContext;
import com.endava.automation.atf.datagenerator.DataGenerator;
import com.endava.automation.atf.manager.FileReaderManager;
import com.endava.automation.atf.screenshot.ScreenShot;
import com.endava.automation.atf.screenshot.ScreenshotType;
import com.endava.automation.atf.utils.CustomWaitConditions;
import io.qameta.allure.Step;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Log4j2
@Getter
public abstract class AbstractPage {

    private static final String FOLDER_KEY = "screenshotFolder";

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final String folder;

    public AbstractPage(WebDriver driver) {
        this.driver = driver;

        // Get explicit wait from configuration
        long explicitWaitSeconds = FileReaderManager.getInstance()
                .getConfigFileReader()
                .getExplicitWait();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitSeconds));

        PageFactory.initElements(driver, this);

        // Get scenario folder from ScenarioContext (created in BeforeHook)
        ScenarioContext ctx = ScenarioContext.get();
        String folderName = ctx.get(FOLDER_KEY, String.class);

        // If no folder found (shouldn't happen in normal flow), generate one
        if (folderName == null) {
            folderName = DataGenerator.folderNameGenerator();
            ctx.set(FOLDER_KEY, folderName);
            log.warn("Screenshot folder not found in context, generated: {}", folderName);
        } else {
            log.debug("Using scenario screenshot folder: {}", folderName);
        }

        this.folder = folderName;
    }

    public WebDriver getDriver() {
        return driver;
    }

    @Step("Take screenshot: {name}")
    public void takeScreenshot(String name) {
        ScreenShot.makeScreenShot(
                ScreenshotType.SCREENSHOT,
                driver,
                folder,
                name,
                null
        );
    }

    @Step("Take full page screenshot: {name}")
    public void takeFullPageScreenshot(String name) {
        ScreenShot.makeScreenShot(
                ScreenshotType.FULL_PAGE,
                driver,
                folder,
                name,
                null
        );
    }

    @Step("Take screenshot of element: {name}")
    public void takeElementScreenshot(WebElement element, String name) {
        ScreenShot.makeScreenShot(
                ScreenshotType.BORDERED_ELEMENT,
                driver,
                folder,
                name,
                element
        );
    }


    //Wait for page to be fully loaded (document ready + AJAX complete)
    @Step("Wait for page to fully load")
    protected void waitForPageFullyLoaded() {
        wait.until(CustomWaitConditions.pageFullyLoaded());
        log.debug("Page fully loaded");
    }


    //Wait for jQuery AJAX calls to complete

    protected void waitForAjaxComplete() {
        wait.until(CustomWaitConditions.jQueryAjaxComplete());
        log.debug("jQuery AJAX completed");
    }

    //Wait for element to stop moving (useful for animated elements)
    protected void waitForElementStopsMoving(WebElement element) {
        wait.until(CustomWaitConditions.elementStopsMoving(element));
        log.debug("Element stopped moving");
    }


    //Wait for Angular to be ready
    protected void waitForAngularReady() {
        wait.until(CustomWaitConditions.angularReady());
        log.debug("Angular ready");
    }
}