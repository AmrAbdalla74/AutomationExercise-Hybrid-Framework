package com.automationexercise.api.DataFactory;

import com.automationexercise.api.pojo.User;
import com.github.javafaker.Faker;

import java.util.UUID;

public class UserDataFactory {

    public static User createRandomUser(){

        Faker faker = new Faker();
        User userPayload = new User();

        userPayload.setName(faker.name().fullName());
        userPayload.setEmail("user_" + UUID.randomUUID() + "@example.com");
        userPayload.setPassword(faker.internet().password());
        userPayload.setTitle("Mr");
        userPayload.setBirthDate("10");
        userPayload.setBirthMonth("May");
        userPayload.setBirthYear("1995");
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setCompany(faker.company().name());
        userPayload.setAddress1(faker.address().streetAddress());
        userPayload.setAddress2(faker.address().secondaryAddress());
        userPayload.setCountry("United States");
        userPayload.setZipCode(faker.address().zipCode());
        userPayload.setState(faker.address().state());
        userPayload.setCity(faker.address().city());
        userPayload.setMobileNumber(faker.phoneNumber().cellPhone());

        return userPayload;
    }
}
