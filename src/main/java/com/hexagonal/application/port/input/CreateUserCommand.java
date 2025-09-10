package com.hexagonal.application.port.input;

/**
 * Command object for creating a new user.
 * This represents the input to the application layer.
 */
public class CreateUserCommand {
    private final String email;
    private final String firstName;
    private final String lastName;

    public CreateUserCommand(String email, String firstName, String lastName) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}