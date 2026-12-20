package com.automationexercise.ui.pages.components;

import com.automationexercise.ui.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class RecommendedItemsComponent extends BasePage {

    private final By recommendedSection =
            By.cssSelector(".recommended_items");

    private final By recommendedHeading =
            By.xpath("//div[contains(@class,'recommended_items')]"
                    + "//h2[contains(translate(normalize-space(.),"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                    + "'abcdefghijklmnopqrstuvwxyz'),'recommended items')]");

    private final By visibleProductNames =
            By.cssSelector(".recommended_items .productinfo p");

    private final By addToCartButtons =
            By.cssSelector(".recommended_items a.add-to-cart");

    public RecommendedItemsComponent(WebDriver driver) {
        super(driver);
    }

    public void scrollToRecommendedItems() {
        WebElement section = waits.waitForVisible(recommendedSection);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        section
                );
    }

    public boolean isRecommendedItemsVisible() {
        return isDisplayed(recommendedHeading);
    }

    public String getFirstVisibleItemName() {
        List<WebElement> names =
                waits.waitForElementsMoreThan(visibleProductNames, 0);

        return names.stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "No visible recommended product was found."
                        )
                )
                .getText()
                .trim();
    }

    public RecommendedItemsComponent addFirstVisibleItemToCart() {
        List<WebElement> buttons =
                waits.waitForElementsMoreThan(addToCartButtons, 0);

        WebElement button = buttons.stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "No visible recommended Add to cart button was found."
                        )
                );

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);

        return this;
    }
}
