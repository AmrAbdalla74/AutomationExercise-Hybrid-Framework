package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.TestCasesPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCasesTest extends BaseTest {

    @Test(
            description = "Test Case 7: Verify Test Cases Page"
    )
    @Story("Test Cases")
    @Description("Verify that the user can navigate to the Test Cases page successfully.")
    public void shouldOpenTestCasesPage() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not displayed."
        );

        TestCasesPage testCasesPage = homePage.openTestCasesPage();

        Assert.assertTrue(
                testCasesPage.isTestCasesPageVisible(),
                "Test Cases page is not displayed."
        );
    }
}
