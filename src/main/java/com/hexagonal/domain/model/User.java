package com.hexagonal.domain.model;

import java.util.Objects;

/**
 * User domain entity representing a user in the system.
 * This is part of the domain layer and contains business logic and invariants.
 */
public class User {
    private final UserId id;
    private final Email email;
    private final String firstName;
    private final String lastName;
    private final UserStatus status;

    public User(UserId id, Email email, String firstName, String lastName, UserStatus status) {
        this.id = Objects.requireNonNull(id, "User ID cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.firstName = Objects.requireNonNull(firstName, "First name cannot be null");
        this.lastName = Objects.requireNonNull(lastName, "Last name cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        
        validateNames();
    }

    private void validateNames() {
        if (firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        if (lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
    }

    public User activate() {
        if (status == UserStatus.ACTIVE) {
            throw new IllegalStateException("User is already active");
        }
        return new User(id, email, firstName, lastName, UserStatus.ACTIVE);
    }

    public User deactivate() {
        if (status == UserStatus.INACTIVE) {
            throw new IllegalStateException("User is already inactive");
        }
        return new User(id, email, firstName, lastName, UserStatus.INACTIVE);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Getters
    public UserId getId() {
        return id;
    }

    public Email getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public UserStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email=" + email +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", status=" + status +
                '}';
    }
}