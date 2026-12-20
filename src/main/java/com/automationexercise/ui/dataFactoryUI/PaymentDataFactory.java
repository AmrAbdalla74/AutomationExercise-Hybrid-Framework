package com.automationexercise.ui.dataFactoryUI;

import com.github.javafaker.Faker;

import java.time.Year;

public class PaymentDataFactory {

    private static final Faker faker = new Faker();

    public static PaymentData createPaymentData() {
        return new PaymentData(
                faker.name().fullName(),
                "4111111111111111",
                "123",
                "12",
                String.valueOf(Year.now().getValue() + 2)
        );
    }
}
