package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.nio.file.Paths;

public class ContactUsPage extends BasePage{

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }


    private final By getInTouchHeading  = By.xpath("//h2[normalize-space()='Get In Touch']");
    private final By nameField          = By.cssSelector("input[data-qa='name']");
    private final By emailField         = By.cssSelector("input[data-qa='email']");
    private final By subjectField       = By.cssSelector("input[data-qa='subject']");
    private final By messageField       = By.cssSelector("textarea[data-qa='message']");
    private final By uploadFile         = By.cssSelector("input[name='upload_file']");
    private final By submitButton       = By.cssSelector("input[data-qa='submit-button']");
    private final By successMessage     = By.cssSelector("div.status.alert.alert-success");
    private final By homeButton         = By.cssSelector("a.btn-success[href='/']");


    public boolean isGetInTouchVisible() {
        return isDisplayed(getInTouchHeading);
    }

    public ContactUsPage  fillContactForm(
            String name,
            String email,
            String subject,
            String message
    ) {
        send(nameField, name);
        send(emailField, email);
        send(subjectField, subject);
        send(messageField, message);
        return this;
    }

    public ContactUsPage uploadFile(String filePath) {
        send(uploadFile, Paths.get(filePath).toAbsolutePath().toString());
        return this;
    }

    public ContactUsPage submitForm() {
        click(submitButton);
        return this;
    }

    public ContactUsPage acceptSubmissionAlert() {
        driver.switchTo().alert().accept();
        return this;
    }

    public boolean isSubmissionSuccessful() {
        return isDisplayed(successMessage);
    }

    public HomePage clickHome() {
        click(homeButton);
        return new HomePage(driver);
    }
}
