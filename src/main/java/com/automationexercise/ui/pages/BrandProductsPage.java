package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BrandProductsPage extends BasePage {

    private final By heading =
            By.cssSelector("h2.title.text-center");

    private final By productCards =
            By.cssSelector(".features_items .product-image-wrapper");

    public BrandProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getText(heading);
    }

    public int getProductsCount() {
        return waits.waitForElementsMoreThan(productCards, 0).size();
    }

    public boolean isUrlContains(String fragment) {
        return driver.getCurrentUrl().contains(fragment);
    }
}
