package com.automationexercise.ui.pages;

import com.automationexercise.ui.pages.components.BrandsSidebarComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends BasePage {
    private final BrandsSidebarComponent brands;


    private final By allProductsHeading         = By.xpath("//h2[normalize-space()='All Products']");
    private final By productCards               = By.cssSelector(".features_items .product-image-wrapper");
    private final By firstViewProductLink       = By.cssSelector(".features_items .product-image-wrapper a[href*='/product_details/']");
    private final By searchInput                = By.cssSelector("input#search_product");
    private final By searchButton               = By.cssSelector("button#submit_search");
    private final By searchedProductsHeading    = By.xpath("//h2[normalize-space()='Searched Products']");
    private final By productNames               = By.cssSelector(".features_items .productinfo p");
    private final By continueShoppingButton     = By.cssSelector("button.close-modal");
    private final By viewCartButton             = By.cssSelector("#cartModal a[href='/view_cart']");


    public ProductsPage(WebDriver driver) {
        super(driver);
        this.brands = new BrandsSidebarComponent(driver);
    }

    public boolean isAllProductsPageVisible() {
        return isDisplayed(allProductsHeading);
    }

    public boolean areProductsVisible() {
        return !waits.waitForElementsMoreThan(productCards, 0).isEmpty();
    }

    public ProductDetailsPage openFirstProduct() {
        click(firstViewProductLink);
        return new ProductDetailsPage(driver);
    }

    public ProductsPage searchProduct(String productName) {
        send(searchInput, productName);
        click(searchButton);
        return this;
    }

    public boolean isSearchedProductsHeadingVisible() {
        return isDisplayed(searchedProductsHeading);
    }

    public List<String> getVisibleProductNames() {
        return waits.waitForElementsMoreThan(productNames, 0)
                .stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .collect(Collectors.toList());
    }

    public boolean areSearchResultsVisible() {
        return !getVisibleProductNames().isEmpty();
    }

    public ProductsPage addProductToCart(int index) {
        List<WebElement> cards =
                waits.waitForElementsMoreThan(productCards, index);

        WebElement card = cards.get(index);

        new Actions(driver)
                .moveToElement(card)
                .perform();

        WebElement addToCart =
                card.findElement(By.cssSelector(".product-overlay a.add-to-cart"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", addToCart);

        return this;
    }

    public ProductsPage continueShopping() {
        click(continueShoppingButton);
        return this;
    }

    public CartPage viewCart() {
        click(viewCartButton);
        return new CartPage(driver);
    }
    public BrandsSidebarComponent brands() {
        return brands;
    }

    public ProductsPage addProductsToCart(int count) {
        for (int i = 0; i < count; i++) {
            addProductToCart(i).continueShopping();
        }
        return this;
    }
}
