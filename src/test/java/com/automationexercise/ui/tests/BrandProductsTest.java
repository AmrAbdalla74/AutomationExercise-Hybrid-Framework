package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.BrandProductsPage;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductsPage;
import com.automationexercise.ui.pages.components.BrandsSidebarComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrandProductsTest extends BaseTest {

    @Test(description = "Test Case 19: View & Cart Brand Products")
    @Story("Brand Products")
    @Description("Verify that selecting different brands displays their brand products.")
    public void shouldViewProductsForDifferentBrands() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "[Home] Home page is not displayed."
        );

        ProductsPage productsPage = homePage.openProductsPage();
        BrandsSidebarComponent sidebar = productsPage.brands();

        Assert.assertTrue(
                sidebar.areBrandsVisible(),
                "[Brand] Brands sidebar is not displayed."
        );

        BrandProductsPage poloPage = sidebar.openBrand("Polo");

        Assert.assertTrue(
                poloPage.getHeading().equalsIgnoreCase("Brand - Polo Products"),
                "[Brand] Polo heading is incorrect."
        );
        Assert.assertTrue(
                poloPage.isUrlContains("/brand_products/Polo"),
                "[Brand] URL is not the Polo brand page."
        );
        Assert.assertTrue(
                poloPage.getProductsCount() > 0,
                "[Brand] No Polo products are displayed."
        );

        BrandProductsPage bibaPage = sidebar.openBrand("Biba");

        Assert.assertTrue(
                bibaPage.getHeading().equalsIgnoreCase("Brand - Biba Products"),
                "[Brand] Biba heading is incorrect."
        );
        Assert.assertTrue(
                bibaPage.isUrlContains("/brand_products/Biba"),
                "[Brand] URL is not the Biba brand page."
        );
        Assert.assertTrue(
                bibaPage.getProductsCount() > 0,
                "[Brand] No Biba products are displayed."
        );
    }
}
