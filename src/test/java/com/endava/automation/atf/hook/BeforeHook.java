package com.endava.automation.atf.hook;

import com.endava.automation.atf.context.ScenarioContext;
import com.endava.automation.atf.datagenerator.DataGenerator;
import com.endava.automation.atf.manager.DriverFactory;
import com.endava.automation.atf.manager.FileReaderManager;
import com.endava.automation.atf.screenshot.CreateFolder;
import com.endava.automation.atf.utils.AllureSetup;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

@Log4j2
public class BeforeHook {

    private static final String DRIVER_KEY = "driver";
    private static final String SCREENSHOT_FOLDER_KEY = "screenshotFolder";

    // Static test run folder - created once per test execution
    private static volatile String testRunFolder = null;

    //Get or create test run folder (FDR_2026-06-24_10-20-52)
    //This folder contains all scenario folders for this test run.
    private static synchronized String getOrCreateTestRunFolder() throws IOException {
        if (testRunFolder == null) {
            testRunFolder = DataGenerator.testRunFolderGenerator();
            CreateFolder.createFolder(testRunFolder);
            log.info("✅ Test run folder created: {}", testRunFolder);
        }
        return testRunFolder;
    }

    //UI SETUP
    //Creates hierarchical screenshot folder structure:
    //FDR_2026-06-24_10-20-52/10:20_Login_with_valid_credentials/
    @Before(value = "@UI", order = 0)
    public void setUpUI(Scenario scenario) throws IOException {

        ScenarioContext.clear();
        ScenarioContext ctx = ScenarioContext.get();

        // Get or create test run folder (shared across all scenarios)
        String runFolder = getOrCreateTestRunFolder();

        // Create scenario-specific folder inside test run folder
        String scenarioFolderName = DataGenerator.scenarioFolderNameGenerator(scenario.getName());
        String fullPath = runFolder + "/" + scenarioFolderName;

        CreateFolder.createFolder(fullPath);
        ctx.set(SCREENSHOT_FOLDER_KEY, fullPath);

        log.info("Screenshot folder: {}/{}", runFolder, scenarioFolderName);

        WebDriver driver = DriverFactory.getInstance().getDriver();
        ctx.set(DRIVER_KEY, driver);

        log.info("UI Test → WebDriver initialized for scenario: {}", scenario.getName());
    }

    //API SETUP
    @Before(value = "@API", order = 0)
    public void setUpAPI() {

        ScenarioContext.clear();
        ScenarioContext ctx = ScenarioContext.get();

        String baseApiUrl = FileReaderManager.getInstance()
                .getConfigFileReader()
                .getBaseApiUrl();

        String apiKey = System.getenv().getOrDefault("REQRES_API_KEY", "");

        //CRITICAL: Validate API key before proceeding
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException(
                    "REQRES_API_KEY environment variable is required for API tests. " +
                            "Please set it before running API tests."
            );
        }

        RestAssured.baseURI = baseApiUrl;

        RestAssured.requestSpecification =
                new RequestSpecBuilder()
                        .setContentType(ContentType.JSON)
                        .addHeader("x-api-key", apiKey)
                        .build();
        ctx.set("BASE_URL", baseApiUrl);

        log.info("""
                ✅ API Test Setup Complete
                ➡ Base URL: %s
                ➡ API Key Loaded Successfully
                """.formatted(baseApiUrl));
    }

    //ALLURE SETUP (RUNS ONCE, THREAD-SAFE)
    //Used centralized AllureSetup
    @Before(order = 1)
    public void setupAllureFiles() {

        log.info("Initializing Allure (centralized setup)...");
        //SINGLE ENTRY POINT (NO DUPLICATION)
        AllureSetup.init();

        log.info("Allure setup complete");
    }
}