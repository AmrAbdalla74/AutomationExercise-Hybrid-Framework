package com.automationexercise.ui.driver;

import com.automationexercise.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;
import java.util.Map;

public final class DriverFactory {

    private static final List<String> BLOCKED_AD_URLS = List.of(
            "*://*doubleclick.net/*",
            "*://*googlesyndication.com/*"
    );

    private DriverFactory() {
    }

    public static WebDriver createDriver() {

        String browser = System.getProperty("browser", ConfigReader.get("browser"))
                .trim()
                .toUpperCase();

        switch (browser) {
            case "CHROME":
                WebDriverManager.chromedriver().setup();
                ChromeDriver chromeDriver = new ChromeDriver();
                blockAds(chromeDriver);
                return chromeDriver;

            case "EDGE":
                WebDriverManager.edgedriver().setup();
                EdgeDriver edgeDriver = new EdgeDriver();
                blockAds(edgeDriver);
                return edgeDriver;

            case "FIREFOX":
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    private static void blockAds(ChromiumDriver driver) {
        driver.executeCdpCommand("Network.enable", Map.of());
        driver.executeCdpCommand("Network.setBlockedURLs", Map.of("urls", BLOCKED_AD_URLS));
    }
}
