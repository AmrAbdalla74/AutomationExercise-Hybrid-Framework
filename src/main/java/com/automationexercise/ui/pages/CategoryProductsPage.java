package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryProductsPage extends BasePage {

    public CategoryProductsPage(WebDriver driver) {
        super(driver);
    }


    private final By categoryHeading =
            By.cssSelector("h2.title.text-center");


    public String getHeading() {
        return getText(categoryHeading);
    }

    public boolean isUrlContains(String fragment) {
        return driver.getCurrentUrl().contains(fragment);
    }
}