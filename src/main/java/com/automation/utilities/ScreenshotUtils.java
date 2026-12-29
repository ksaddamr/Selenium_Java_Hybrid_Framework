package com.automation.utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        TakesScreenshot screenshot =
                (TakesScreenshot) driver;

        File source = screenshot.getScreenshotAs(
                OutputType.FILE);

        String folderPath = System.getProperty("user.dir")
                + "/screenshots/";

        String timestamp = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter
                .ofPattern("yyyy-MM-dd_HH-mm-ss"));

        Path destination = Paths.get(
                folderPath + testName + "_" + timestamp + ".png");

        try {
            Files.createDirectories(destination.getParent());

            Files.copy(source.toPath(), destination,
                    StandardCopyOption.REPLACE_EXISTING);

            return destination.toString();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}