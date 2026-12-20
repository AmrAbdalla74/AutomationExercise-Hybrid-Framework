package com.automationexercise.ui.pages.components;

import com.automationexercise.ui.pages.BasePage;
import com.automationexercise.ui.pages.BrandProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BrandsSidebarComponent extends BasePage {

    public BrandsSidebarComponent(WebDriver driver) {
        super(driver);
    }

    private final By brandsSidebar =
            By.cssSelector("div.brands_products");

    public boolean areBrandsVisible() {
        return isDisplayed(brandsSidebar);
    }

    public BrandProductsPage openBrand(String brandName) {
        By brandLink = By.xpath(
                "//div[contains(@class,'brands_products')]"
                        + "//a[contains(normalize-space(.),'"
                        + brandName + "')]"
        );

        click(brandLink);
        return new BrandProductsPage(driver);
    }
}
