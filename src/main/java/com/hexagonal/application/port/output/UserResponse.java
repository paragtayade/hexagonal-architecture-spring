package com.hexagonal.application.port.output;

import com.hexagonal.domain.model.User;

/**
 * Response object representing a user in the application layer.
 * This is used to transfer user data between layers.
 */
public class UserResponse {
    private final String id;
    private final String email;
    private final String firstName;
    private final String lastName;
    private final String fullName;
    private final String status;

    public UserResponse(String id, String email, String firstName, String lastName, 
                       String fullName, String status) {
        this.id = id;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = fullName;
        this.status = status;
    }

    public static UserResponse from(User user) {
        return new UserResponse(
            user.getId().getValue(),
            user.getEmail().getValue(),
            user.getFirstName(),
            user.getLastName(),
            user.getFullName(),
            user.getStatus().getDisplayName()
        );
    }

    public String getId() {
        return id;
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

    public String getFullName() {
        return fullName;
    }

    public String getStatus() {
        return status;
    }
}