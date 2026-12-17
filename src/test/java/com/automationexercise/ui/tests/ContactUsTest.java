package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.dataFactoryUI.ContactData;
import com.automationexercise.ui.dataFactoryUI.ContactDataFactory;
import com.automationexercise.ui.pages.ContactUsPage;
import com.automationexercise.ui.pages.HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class ContactUsTest extends BaseTest {

    @Test(
            description = "Test Case 6: Contact Us Form"
    )
    @Story("Contact Us")
    @Description("Verify that the user can submit the Contact Us form successfully.")
    public void contactUsFormSubmissionTest() {
        HomePage homePage = new HomePage(driver);
        ContactData contactData = ContactDataFactory.createContactData();

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not displayed."
        );

        ContactUsPage contactUsPage = homePage.openContactUsPage();
        Assert.assertTrue(
                contactUsPage.isGetInTouchVisible(),
                "Get In Touch section is not displayed."
        );

        String filePath = Path.of(
                "src", "test", "resources", "sample.txt"
        ).toAbsolutePath().toString();
        contactUsPage
                .fillContactForm(
                contactData.getName(),
                contactData.getEmail(),
                contactData.getSubject(),
                contactData.getMessage()
                )
                .uploadFile(filePath)
                .submitForm()
                .acceptSubmissionAlert();
        Assert.assertTrue(
                contactUsPage.isSubmissionSuccessful(),
                "Contact Us success message is not displayed."
        );

        homePage = contactUsPage.clickHome();
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not displayed."
        );
    }
}