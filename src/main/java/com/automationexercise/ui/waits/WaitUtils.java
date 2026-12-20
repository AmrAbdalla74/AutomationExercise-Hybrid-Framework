package com.automationexercise.ui.waits;

import com.automationexercise.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {

    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        int timeout = Integer.parseInt(ConfigReader.get("timeout"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public List<WebElement> waitForElementsMoreThan(By locator, int count) {
        return wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, count));
    }

    public boolean waitForInvisibility(WebElement element) {
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }

    public void waitForScrollToTop() {
        wait.until(driver ->
                ((Number) ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return window.pageYOffset"))
                        .longValue() == 0
        );
    }
}
