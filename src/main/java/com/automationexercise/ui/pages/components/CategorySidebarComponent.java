package com.automationexercise.ui.pages.components;

import com.automationexercise.ui.pages.BasePage;
import com.automationexercise.ui.pages.CategoryProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategorySidebarComponent extends BasePage {

    public CategorySidebarComponent(WebDriver driver) {
        super(driver);
    }

    private final By sidebar = By.cssSelector("div.left-sidebar");

    public boolean isCategoriesVisible() {
        return isDisplayed(sidebar);
    }

    public CategoryProductsPage openSubCategory(
            String category,
            String subCategory
    ) {
        By categoryLink = By.cssSelector(
                "a[data-toggle='collapse'][href='#" + category + "']"
        );

        click(categoryLink);

        By subCategoryLink = By.xpath(
                "//div[@id='" + category + "']//a[normalize-space()='"
                        + subCategory + "']"
        );

        click(subCategoryLink);

        return new CategoryProductsPage(driver);
    }


}
