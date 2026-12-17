package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private final By productName    = By.cssSelector(".product-information h2");
    private final By category       = By.xpath("//div[contains(@class,'product-information')]/p[contains(.,'Category:')]");
    private final By price          = By.cssSelector(".product-information span span");
    private final By availability   = By.xpath("//div[contains(@class,'product-information')]//p[./b[normalize-space()='Availability:']]");
    private final By condition      = By.xpath("//div[contains(@class,'product-information')]//p[./b[normalize-space()='Condition:']]");
    private final By brand          = By.xpath("//div[contains(@class,'product-information')]//p[./b[normalize-space()='Brand:']]");



    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDetailsVisible() {
        return isDisplayed(productName);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getCategory() {
        return getText(category);
    }

    public String getPrice() {
        return getText(price);
    }

    public String getAvailability() {
        return getText(availability);
    }

    public String getCondition() {
        return getText(condition);
    }

    public String getBrand() {
        return getText(brand);
    }
}
