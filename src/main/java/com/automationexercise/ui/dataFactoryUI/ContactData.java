package com.automationexercise.ui.dataFactoryUI;

public class ContactData {
    private final String name;
    private final String email;
    private final String subject;
    private final String message;

    public ContactData(String name, String email, String subject, String message) {
        this.name = name;
        this.email = email;
        this.subject = subject;
        this.message = message;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getSubject() { return subject; }
    public String getMessage() { return message; }
}
