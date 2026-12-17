package com.automationexercise.ui.dataFactoryUI;

import com.github.javafaker.Faker;

public class ContactDataFactory {
    private static final Faker faker = new Faker();

    public static ContactData createContactData() {
        return new ContactData(
                faker.name().fullName(),
                faker.internet().emailAddress(),
                faker.lorem().sentence(3),
                faker.lorem().paragraph()
        );
    }
}
