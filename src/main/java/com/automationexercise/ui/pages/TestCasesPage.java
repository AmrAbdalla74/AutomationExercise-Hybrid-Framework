package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage extends BasePage{

    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    private final By testCasesHeading = By.cssSelector("h2.title.text-center");


    public boolean isTestCasesPageVisible() {
        return isDisplayed(testCasesHeading);
    }

}
