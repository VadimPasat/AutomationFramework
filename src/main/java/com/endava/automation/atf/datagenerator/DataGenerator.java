package com.endava.automation.atf.datagenerator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;


public class DataGenerator {

    private static final Random RANDOM = new Random();
    private static final String ALPHABET = "qQwWeErRtTyYuUiIoOpPaAsSdDfFgGhHjJkKlLzZxXcCvVbBnNmM";

    // Screen Shot name generator based on current date and time
    public static String screenShotNameGenerator() {
        return "IMG_" + generateNumericName();
    }

    // Folder name generator based on current date and time
    public static String folderNameGenerator() {
        return "FDR_" + generateNumericName();
    }

    //Generate folder name based on scenario name.
    //Format: HH-MM_Scenario_Name (Windows-compatible)
    //Example: 10-20_Login_with_valid_credentials
    public static String scenarioFolderNameGenerator(String scenarioName) {
        if (scenarioName == null || scenarioName.isBlank()) {
            return LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH-mm-ss"));
        }

        // Sanitize scenario name for filesystem
        String sanitized = scenarioName
                .replaceAll("[^a-zA-Z0-9\\s-]", "_")  // Replace special chars
                .replaceAll("\\s+", "_")               // Replace spaces
                .replaceAll("_{2,}", "_")              // Remove duplicate underscores
                .trim();

        // Add time prefix (HH-MM format - Windows compatible, no colon)
        String timePrefix = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH-mm"));

        return timePrefix + "_" + sanitized;
    }


    //Generate test run folder name.
    //Format: FDR_YYYY-MM-DD_HH-MM-SS
    //Example: FDR_2026-06-24_10-20-52
    //This folder will contain all scenario folders for this test run.
    public static String testRunFolderGenerator() {
        return "FDR_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
    }

    private static String generateNumericName() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
    }

    public static String generateRandomString(int stringLength) {
        return "Test" + lettersRandomizer(stringLength) + generateRandomNumber();
    }

    public static String generateRandomEmail(int stringLength) {
        return (lettersRandomizer(stringLength) + generateRandomNumber() + "@" +
                lettersRandomizer(varRandomizer(5)) +
                "." + lettersRandomizer(2)).toLowerCase();
    }

    private static int varRandomizer(int stringLength) {
        return RANDOM.nextInt(stringLength) + 2;
    }

    private static String lettersRandomizer(int x) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < x; i++) {
            result.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return result.toString();
    }

    public static String generateRandomNumber() {
        return "" + RANDOM.nextInt(9999);
    }
}