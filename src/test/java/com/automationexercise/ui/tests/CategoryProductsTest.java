package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.CategoryProductsPage;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.components.CategorySidebarComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CategoryProductsTest extends BaseTest {

    @Test(description = "Test Case 18: View Category Products")
    @Story("Product Categories")
    @Description("Verify that Women and Men category product pages are displayed.")
    public void shouldViewCategoryProducts() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "[Home] Home page is not displayed."
        );

        CategorySidebarComponent sidebar = homePage.categories();

        Assert.assertTrue(
                sidebar.isCategoriesVisible(),
                "[Category] Categories sidebar is not displayed."
        );

        CategoryProductsPage womenPage =
                sidebar.openSubCategory("Women", "Dress");

        Assert.assertTrue(
                womenPage.getHeading().equalsIgnoreCase("Women - Dress Products"),
                "[Category] Women Dress heading is incorrect."
        );

        Assert.assertTrue(
                womenPage.isUrlContains("/category_products/1"),
                "[Category] URL is not the Women Dress category."
        );

        CategoryProductsPage menPage =
                sidebar.openSubCategory("Men", "Tshirts");

        Assert.assertTrue(
                menPage.getHeading().equalsIgnoreCase("Men - Tshirts Products"),
                "[Category] Men Tshirts heading is incorrect."
        );

        Assert.assertTrue(
                menPage.isUrlContains("/category_products/3"),
                "[Category] URL is not the Men Tshirts category."
        );
    }
}
