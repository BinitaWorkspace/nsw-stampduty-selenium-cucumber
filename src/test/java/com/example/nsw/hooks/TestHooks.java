package com.example.nsw.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.monte.media.Format;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;

import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class TestHooks {
    public static WebDriver driver;

    private ScreenRecorder screenRecorder;
    private File videoOutputDir;
    private String scenarioFolderName;

    @Before
    public void setUp(Scenario scenario) throws Exception {
        WebDriverManager.chromedriver().setup();

        Path tempProfileDir = Files.createTempDirectory("chrome-profile-");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");
        options.addArguments("--user-data-dir=" + tempProfileDir);

        driver = new ChromeDriver(options);

        // Prepare evidence folder per scenario
        scenarioFolderName = sanitize(scenario.getName()) + "_" + timestamp();
        Path scenarioDir = Path.of("target", "evidence", scenarioFolderName);
        Files.createDirectories(scenarioDir);
        videoOutputDir = scenarioDir.toFile();

        // Start screen recording
        startRecording(videoOutputDir);
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            // Stop recording and attach AVI video
            File aviFile = stopRecording();
            if (aviFile != null && aviFile.exists()) {
                byte[] videoBytes = Files.readAllBytes(aviFile.toPath());
                scenario.attach(videoBytes, "video/avi", "Execution Video");
            }

            // Always take a screenshot (pass or fail)
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Final Screenshot");

                // Save screenshot to evidence folder
                Path screenshotPath = Path.of(videoOutputDir.getAbsolutePath(),
                                              sanitize(scenario.getName()) + "_final.png");
                Files.write(screenshotPath, screenshot);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    // --- Video recording helpers ---

    private void startRecording(File outputDir) throws Exception {
        GraphicsConfiguration gc = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice()
                .getDefaultConfiguration();

        java.awt.Rectangle captureArea = new java.awt.Rectangle(
                java.awt.Toolkit.getDefaultToolkit().getScreenSize()
        );

        screenRecorder = new ScreenRecorder(
                gc,
                captureArea,
                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                new Format(MediaTypeKey, MediaType.VIDEO,
                        EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        DepthKey, 24,
                        FrameRateKey, Rational.valueOf(15),
                        QualityKey, 1.0f,
                        KeyFrameIntervalKey, 15 * 60),
                new Format(MediaTypeKey, MediaType.VIDEO,
                        EncodingKey, "black",
                        FrameRateKey, Rational.valueOf(30)),
                null,
                outputDir
        );
        screenRecorder.start();
    }

    private File stopRecording() throws Exception {
        if (screenRecorder != null) {
            screenRecorder.stop();
            File[] files = videoOutputDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".avi"));
            if (files != null && files.length > 0) {
                File latest = mostRecent(files);
                File renamed = new File(videoOutputDir, scenarioFolderName + ".avi");
                if (!renamed.exists()) {
                    Files.move(latest.toPath(), renamed.toPath());
                }
                return renamed.exists() ? renamed : latest;
            }
        }
        return null;
    }

    private static File mostRecent(File[] files) {
        File latest = files[0];
        for (File f : files) {
            if (f.lastModified() > latest.lastModified()) {
                latest = f;
            }
        }
        return latest;
    }

    private static String sanitize(String input) {
        return input.replaceAll("[^a-zA-Z0-9._-]", "_");
    }

    private static String timestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    }
}